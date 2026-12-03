package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.AnswerRequestDTO;
import com.querynest.qnacore.dtos.AnswerResponseDTO;
import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Question;
import com.querynest.qnacore.entities.User;

public class AnswerAdapter {
    public static AnswerResponseDTO toAnswerResponseDTO(Answer answer, Long questionId) {
        AnswerResponseDTO answerResponseDTO = new AnswerResponseDTO();
        answerResponseDTO.setId(answer.getId());
        answerResponseDTO.setContent(answer.getContent());
        answerResponseDTO.setQuestionId(questionId);
        answerResponseDTO.setLikeCount(answer.getLikeCount());
        answerResponseDTO.setCommentCount(answer.getCommentCount());
        answerResponseDTO.setAuthorId(answer.getUser().getId());
        answerResponseDTO.setAuthorName(answer.getUser().getUsername());
        answerResponseDTO.setCreatedAt(answer.getCreatedAt());
        answerResponseDTO.setUpdatedAt(answer.getUpdatedAt());
        return answerResponseDTO;
    }

    public static Answer toAnswerEntity(AnswerRequestDTO requestDTO, User user, Question question){
        Answer answer = new Answer();
        answer.setContent(requestDTO.getContent());
        answer.setUser(user);
        answer.setQuestion(question);
        return answer;
    }
}
