package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.QuestionSearchResponseDTO;
import com.querynest.qnacore.entities.documents.QuestionDocument;

public class QuestionSearchAdapter {
    public static QuestionSearchResponseDTO toQuestionSearchResponseDTO(QuestionDocument questionDocument) {
        return QuestionSearchResponseDTO.builder()
                .id(questionDocument.getQuestionId())
                .content(questionDocument.getContent())
                .heading(questionDocument.getHeading())
                .authorName(questionDocument.getAuthorName())
                .authorId(questionDocument.getAuthorId())
                .build();
    }
}
