package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.AnswerAdapter;
import com.querynest.qnacore.adapter.CommentAdapter;
import com.querynest.qnacore.adapter.OutBoxEventAdapter;
import com.querynest.qnacore.dtos.*;
import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Comment;
import com.querynest.qnacore.entities.Question;
import com.querynest.qnacore.entities.User;
import com.querynest.qnacore.exceptions.AnswerCannotBeSavedException;
import com.querynest.qnacore.exceptions.AnswerNotFoundException;
import com.querynest.qnacore.jsons.EntityCommentedEventJSON;
import com.querynest.qnacore.repositories.AnswerRepository;
import com.querynest.qnacore.repositories.OutBoxRepository;
import com.querynest.qnacore.repositories.QuestionRepository;
import com.querynest.qnacore.repositories.UserRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Optional;

import static com.querynest.qnacore.utils.NameConsts.QUESTION;

@Service
public class AnswerService {
    AnswerRepository answerRepository;
    UserRepository userRepository;
    QuestionRepository questionRepository;
    OutBoxRepository outBoxRepository;
    JsonMapper jsonMapper;

    public AnswerService(AnswerRepository answerRepository, UserRepository userRepository, QuestionRepository questionRepository, JsonMapper jsonMapper, OutBoxRepository outBoxRepository){
        this.answerRepository = answerRepository;
        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.jsonMapper = jsonMapper;
        this.outBoxRepository = outBoxRepository;
    }

    @Transactional
    @CachePut(value = "answers", key = "#result.id")
    public AnswerResponseDTO createAnswer(Long userId , AnswerRequestDTO answerRequestDTO){
        User user = this.userRepository.getReferenceById(userId);
        Question question = this.questionRepository.getReferenceById(answerRequestDTO.getQuestionId());
        Answer answer = AnswerAdapter.toAnswerEntity(answerRequestDTO, user, question);
        answer.setLikeCount(0L);
        answer.setCommentCount(0L);
        try{
            Answer savedAnswer = this.answerRepository.save(answer);

            //Create a ANSWER_COUNT_UPDATED event in outbox
            String payload = this.jsonMapper.writeValueAsString(new EntityCommentedEventJSON(QUESTION , answerRequestDTO.getQuestionId()));
            this.outBoxRepository.save(OutBoxEventAdapter.toQuestionAnswerCountUpdatedEvent(answerRequestDTO.getQuestionId(), payload));

            return AnswerAdapter.toAnswerResponseDTO(savedAnswer, question.getId());
        }catch (DataIntegrityViolationException e){
            throw new AnswerCannotBeSavedException("Answer Cannot Be Saved");
        }
    }

    @Cacheable(value = "answers", key = "#answerId")
    public AnswerResponseDTO getAnswerById(Long answerId){
        Optional<Answer> answer =  this.answerRepository.findById(answerId);
        if(answer.isPresent()) return AnswerAdapter.toAnswerResponseDTO(answer.get(), answer.get().getQuestion().getId());
        throw new AnswerNotFoundException("Answer " + answerId + " Not Found");
    }

    public List<AnswerResponseDTO> getAllAnswers(List<Long> answerIds){
        List<Answer> answers = this.answerRepository.findAllById(answerIds);
        return answers.stream().map(answer -> AnswerAdapter.toAnswerResponseDTO(answer, answer.getQuestion().getId())).toList();
    }

    @CacheEvict(value = "answers", key = "#answerId")
    public Boolean deleteAnswerById(Long answerId, Long userId){
        Optional<Answer> answer =  this.answerRepository.findByIdAndAuthorId(answerId, userId);
        if(answer.isPresent()){
            this.answerRepository.deleteById(answerId);
            return true;
        }
        throw new AnswerNotFoundException("Answer " + answerId + " Not Found");
    }

    @CachePut(value = "answers", key = "#result.id")
    public AnswerResponseDTO updateAnswerById(AnswerRequestDTO requestDTO, Long userId, Long answerId ){
        Optional<Answer> answer =  this.answerRepository.findByIdAndAuthorId(answerId, userId);
        if(answer.isPresent()){
            if(requestDTO.getContent() != null) answer.get().setContent(requestDTO.getContent());

            Answer updatedAnswer = this.answerRepository.save(answer.get());
            return AnswerAdapter.toAnswerResponseDTO(updatedAnswer, updatedAnswer.getQuestion().getId());
        }
        throw new AnswerNotFoundException("Answer " + answerId + " Not Found");
    }

    @Cacheable(value = "answers", key = " 'commentsForAnswer:' +  #answerId")
    public CommentsForAnswerCommentResponseDTO getCommentsForAnswer(Long answerId, Long cursorId, Integer limit){
        List<Comment> comments;
        if(cursorId == null) comments = this.answerRepository.findCommentsByAnswerId(answerId, limit);
        else comments = this.answerRepository.findCommentsByAnswerId(answerId,cursorId,limit);

        List<CommentResponseDTO> commentResponses = comments.stream().map(comment -> CommentAdapter.toCommentResponseDTO(comment , answerId, null)).toList();
        return new CommentsForAnswerCommentResponseDTO(commentResponses, comments.isEmpty() ? null : comments.getLast().getId());
    }


}
