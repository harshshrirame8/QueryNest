package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.AnswerResponseDTO;
import com.querynest.qnacore.entities.Answer;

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
        return answerResponseDTO;
    }
}
