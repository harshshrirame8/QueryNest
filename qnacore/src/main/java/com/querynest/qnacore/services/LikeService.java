package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.OutBoxEventAdapter;
import com.querynest.qnacore.exceptions.DislikeFailedException;
import com.querynest.qnacore.exceptions.LikeFailedException;
import com.querynest.qnacore.jsons.QuestionAnswerLikedEventJSON;
import com.querynest.qnacore.repositories.LikeRepository;
import com.querynest.qnacore.repositories.OutBoxRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

import static com.querynest.qnacore.utils.NameConsts.*;


@Service
public class LikeService {
    private final LikeRepository likeRepository;
    private final OutBoxRepository outBoxRepository;
    private final JsonMapper jsonMapper;

    public LikeService(LikeRepository likeRepository, OutBoxRepository outBoxRepository, JsonMapper jsonMapper) {
        this.likeRepository = likeRepository;
        this.outBoxRepository = outBoxRepository;
        this.jsonMapper = jsonMapper;
    }

    @Transactional
    public void likeAnswer(Long userId, Long answerId) {
        try{
            this.likeRepository.insertLikeForAnswer(answerId,userId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(ANSWER , answerId));
            this.outBoxRepository.save(OutBoxEventAdapter.toAnswerLikeCountUpdatedEvent(answerId,payload));
        }catch (DataIntegrityViolationException e){
            throw new LikeFailedException("Like failed for answer ");
        }
    }

    @Transactional
    public void likeQuestion(Long userId, Long questionId) {
        try{
            this.likeRepository.insertLikeForQuestion(questionId, userId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(QUESTION , questionId));
            this.outBoxRepository.save(OutBoxEventAdapter.toQuestionLikeCountUpdatedEvent(questionId,payload));
        }catch (DataIntegrityViolationException e){
            throw new LikeFailedException("Like failed for question ");
        }
    }

    @Transactional
    public void dislikeQuestion(Long userId, Long questionId) {
        try{
            int rowsAffected = this.likeRepository.deleteLikeForQuestion(questionId, userId);
            if(rowsAffected == 0){
                throw new DislikeFailedException("Dislike failed for question. User  has not liked the question");
            }
            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(QUESTION , questionId));
            this.outBoxRepository.save(OutBoxEventAdapter.toQuestionLikeCountUpdatedEvent(questionId,payload));
        }catch (DataIntegrityViolationException e){
            throw new DislikeFailedException("Dislike failed for question ");
        }
    }

    @Transactional
    public void dislikeAnswer(Long userId, Long answerId) {
        try{
            int rowsAffected = this.likeRepository.deleteLikeForAnswer(answerId, userId);
            if(rowsAffected == 0){
                throw new DislikeFailedException("Dislike failed for answer. User  has not liked the answer");
            }
            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(ANSWER , answerId));
            this.outBoxRepository.save(OutBoxEventAdapter.toAnswerLikeCountUpdatedEvent(answerId,payload));
        }catch (DataIntegrityViolationException e){
            throw new DislikeFailedException("Dislike failed for answer ");
        }
    }
}
