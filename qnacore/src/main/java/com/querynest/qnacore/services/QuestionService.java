package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.AnswerAdapter;
import com.querynest.qnacore.adapter.OutBoxEventAdapter;
import com.querynest.qnacore.adapter.QuestionAdapter;
import com.querynest.qnacore.dtos.*;
import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Question;
import com.querynest.qnacore.entities.Tag;
import com.querynest.qnacore.entities.User;
import com.querynest.qnacore.exceptions.QuestionCannotBeDeletedException;
import com.querynest.qnacore.exceptions.QuestionCannotBeSavedException;
import com.querynest.qnacore.exceptions.QuestionCannotBeUpdatedException;
import com.querynest.qnacore.exceptions.QuestionNotFoundException;
import com.querynest.qnacore.jsons.QuestionUpdateEventJSON;
import com.querynest.qnacore.repositories.OutBoxRepository;
import com.querynest.qnacore.repositories.QuestionRepository;
import com.querynest.qnacore.repositories.TagRepository;
import com.querynest.qnacore.repositories.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class QuestionService {
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final TagRepository tagRepository;
    private final OutBoxRepository outBoxRepository;
    private final JsonMapper jsonMapper;

    public QuestionService(QuestionRepository questionRepository, UserRepository userRepository, TagRepository tagRepository, OutBoxRepository outBoxRepository, JsonMapper jsonMapper) {
        this.questionRepository = questionRepository;
        this.userRepository = userRepository;
        this.tagRepository = tagRepository;
        this.outBoxRepository = outBoxRepository;
        this.jsonMapper = jsonMapper;
    }

    @Transactional
    @CachePut(value = "questions", key = "#result.id")
    public QuestionResponseDTO createQuestion(QuestionRequestDTO questionRequestDTO, Long userId){
        Question question = QuestionAdapter.toQuestionEntity(questionRequestDTO);

        User user = this.userRepository.getReferenceById(userId);
        question.setUser(user);
        question.setTags(new HashSet<>());
        questionRequestDTO.getListOfTags().forEach(tagId -> {
            Tag tagReference = this.tagRepository.getReferenceById(tagId);
            question.getTags().add(tagReference);
        });
        question.setLikeCount(0L);
        question.setAnswerCount(0L);

        Question savedQuestion;
        try{
            //Save the question entity to the database
            savedQuestion = questionRepository.save(question);
        }catch (DataIntegrityViolationException e){
            throw new QuestionCannotBeSavedException("Question Cannot Be Saved");
        }

        //Create a QUESTION_CREATED event in outbox
        String payload = this.jsonMapper.writeValueAsString(new QuestionUpdateEventJSON(savedQuestion.getId(), savedQuestion.getHeading(), savedQuestion.getContent(), questionRequestDTO.getListOfTags(), userId, savedQuestion.getUser().getUsername()));
        this.outBoxRepository.save(OutBoxEventAdapter.toQuestionCreatedEvent(savedQuestion.getId(), payload));

        return QuestionAdapter.toQuestionResponseDTOWithTags(savedQuestion);
    }

    @Cacheable(value = "questions", key = "#questionId")
    public QuestionResponseDTO findQuestionById(Long questionId){
        Optional<Question> question = this.questionRepository.findById(questionId);
        if(question.isEmpty()) throw new QuestionNotFoundException();
        return QuestionAdapter.toQuestionResponseDTOWithTags(question.get());
    }

    public  List<QuestionResponseDTO> findAllQuestions(List<Long> questionIds){
        List<Question> questions = this.questionRepository.findAllById(questionIds);
        return questions.stream().map(QuestionAdapter::toQuestionResponseDTOWithTags).collect(Collectors.toList());
    }

    @CacheEvict(value = "questions", key = "#questionId")
    @Transactional
    public void deleteQuestionById(Long questionId, Long authorId){
        Optional<Question> questionOptional = this.questionRepository.findByIdAndAuthorId(questionId, authorId);
        if(questionOptional.isEmpty()) throw new QuestionCannotBeDeletedException();
        this.questionRepository.deleteById(questionId);

        //Create a QUESTION_DELETED event in outbox
        String payload = this.jsonMapper.writeValueAsString(new QuestionUpdateEventJSON(questionId, null, null, null, authorId, questionOptional.get().getUser().getUsername()));
        this.outBoxRepository.save(OutBoxEventAdapter.toQuestionDeletedEvent(questionId, payload));
    }

    @CachePut(value = "questions", key = "#result.id")
    public QuestionResponseDTO updateQuestion(Long questionId, QuestionRequestDTO questionRequestDTO, Long authorId){
        Optional<Question> questionOptional = this.questionRepository.findByIdAndAuthorId(questionId, authorId);
        if(questionOptional.isEmpty()) throw new QuestionCannotBeUpdatedException();
        Question question = questionOptional.get();
        if(questionRequestDTO.getHeading() != null) question.setHeading(questionRequestDTO.getHeading());
        if(questionRequestDTO.getContent() != null) question.setContent(questionRequestDTO.getContent());
        if(questionRequestDTO.getListOfTags() != null){
            question.getTags().clear();
            questionRequestDTO.getListOfTags().forEach(tagId -> {
                Tag tagReference = this.tagRepository.getReferenceById(tagId);
                question.getTags().add(tagReference);
            });
        }
        Question updatedQuestion = this.questionRepository.save(question);

        //Create a QUESTION_UPDATED event in outbox
        String payload = this.jsonMapper.writeValueAsString(new QuestionUpdateEventJSON(updatedQuestion.getId(), updatedQuestion.getHeading(), updatedQuestion.getContent(), questionRequestDTO.getListOfTags(), authorId, questionOptional.get().getUser().getUsername()));
        this.outBoxRepository.save(OutBoxEventAdapter.toQuestionUpdatedEvent(updatedQuestion.getId(), payload));

        return QuestionAdapter.toQuestionResponseDTOWithTags(updatedQuestion);
    }

    @Cacheable(value = "questions", key = "'answersForQuestion:' + #questionId")
    public AnswersForQuestionDTO getAnswersForQuestion(Long questionId, Long cursorId, Long cursorCount, Integer limit) {
        List<Answer> answers;
        if(cursorId == null) answers = this.questionRepository.findAnswersByQuestionId(questionId, limit);
        else answers = this.questionRepository.findAnswersByQuestionId(questionId, cursorId, cursorCount, limit);

        if(answers.isEmpty()) return new AnswersForQuestionDTO(List.of(), null, null);
        List<AnswerResponseDTO> answerResponseDTOs = answers.stream()
                .map(answer -> AnswerAdapter.toAnswerResponseDTO(answer, questionId)).toList();
        return new AnswersForQuestionDTO(answerResponseDTOs, answers.getLast().getId(), answers.getLast().getLikeCount());
    }

}
