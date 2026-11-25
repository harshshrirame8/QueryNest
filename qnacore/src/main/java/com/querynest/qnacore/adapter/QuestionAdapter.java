package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.QuestionRequestDTO;
import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.entities.Question;
import com.querynest.qnacore.entities.Tag;

import java.util.ArrayList;
import java.util.List;

public class QuestionAdapter {

    public static QuestionResponseDTO toQuestionResponseDTO(Question question) {
        return QuestionResponseDTO.builder()
                .heading(question.getHeading())
                .content(question.getContent())
                .id(question.getId())
                .authorId(question.getUser().getId())
                .authorName(question.getUser().getUsername())
                .answerCount(question.getAnswerCount())
                .likeCount(question.getLikeCount())
                .createdAt(question.getCreatedAt())
                .updatedAt(question.getUpdatedAt())
                .build();
    }

    public static QuestionResponseDTO toQuestionResponseDTOWithTags(Question question) {
        List<Long> tagIds = question.getTags().stream().map(Tag::getId).toList();
        QuestionResponseDTO questionResponseDTO = toQuestionResponseDTO(question);
        questionResponseDTO.setTagIds(tagIds);
        return questionResponseDTO;
    }

    public static Question toQuestionEntity(QuestionRequestDTO questionRequestDTO) {
        return Question.builder()
                .heading(questionRequestDTO.getHeading())
                .content(questionRequestDTO.getContent())
                .build();
    }
}