package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.entities.Tag;
import com.querynest.qnacore.entities.feed.FeedEntry;

public class FeedEntryAdapter {
    public static QuestionResponseDTO toQuestionResponseDTO(FeedEntry feedEntry) {
        return QuestionResponseDTO.builder()
                .id(feedEntry.getQuestion().getId())
                .authorId(feedEntry.getQuestion().getUser().getId())
                .authorName(feedEntry.getQuestion().getUser().getUsername())
                .heading(feedEntry.getQuestion().getHeading())
                .content(feedEntry.getQuestion().getContent())
                .likeCount(feedEntry.getQuestion().getLikeCount())
                .answerCount(feedEntry.getQuestion().getAnswerCount())
                .tagIds(feedEntry.getQuestion().getTags().stream().map(Tag::getId).toList())
                .createdAt(feedEntry.getQuestion().getCreatedAt())
                .updatedAt(feedEntry.getQuestion().getUpdatedAt())
                .build();
    }
}
