package com.querynest.qnacore.services;

import com.querynest.qnacore.adapter.OutBoxEventAdapter;
import com.querynest.qnacore.dtos.QuestionAnswerLikedEventJSON;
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
    public Boolean likeAnswer(Long userId, Long answerId) {
        try{
            this.likeRepository.insertLikeForAnswer(answerId,userId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(ANSWER , answerId));
            this.outBoxRepository.save(OutBoxEventAdapter.toAnswerLikeCountUpdatedEvent(answerId,payload));
        }catch (DataIntegrityViolationException e){
            return false;
        }
        return true;
    }

    @Transactional
    public Boolean likeQuestion(Long userId, Long questionId) {
        try{
            this.likeRepository.insertLikeForQuestion(userId, questionId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(QUESTION , questionId));
            this.outBoxRepository.save(OutBoxEventAdapter.toQuestionLikeCountUpdatedEvent(questionId,payload));
        }catch (DataIntegrityViolationException e){
            return false;
        }
        return true;
    }

    @Transactional
    public Boolean dislikeQuestion(Long userId, Long questionId) {
        try{
            this.likeRepository.deleteLikeForQuestion(userId, questionId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(QUESTION , questionId));
            this.outBoxRepository.save(OutBoxEventAdapter.toQuestionLikeCountUpdatedEvent(questionId,payload));
        }catch (DataIntegrityViolationException e){
            return false;
        }
        return true;
    }

    @Transactional
    public Boolean dislikeAnswer(Long userId, Long answerId) {
        try{
            this.likeRepository.deleteLikeForAnswer(userId, answerId);

            String payload = this.jsonMapper.writeValueAsString(new QuestionAnswerLikedEventJSON(ANSWER , answerId));
            this.outBoxRepository.save(OutBoxEventAdapter.toAnswerLikeCountUpdatedEvent(answerId,payload));
        }catch (DataIntegrityViolationException e){
            return false;
        }
        return true;
    }
}
