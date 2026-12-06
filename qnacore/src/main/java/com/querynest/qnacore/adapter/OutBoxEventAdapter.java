package com.querynest.qnacore.adapter;

import com.querynest.qnacore.entities.outbox.EventType;
import com.querynest.qnacore.entities.outbox.OutBoxEvent;

public class OutBoxEventAdapter {
    public static OutBoxEvent toQuestionCreatedEvent(Long questionId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.QUESTION_CREATED)
                .payload(payload)
                .entityId(questionId)
                .build();
    }

    public static OutBoxEvent toQuestionUpdatedEvent(Long questionId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.QUESTION_UPDATED)
                .payload(payload)
                .entityId(questionId)
                .build();
    }

    public static OutBoxEvent toQuestionDeletedEvent(Long questionId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.QUESTION_DELETED)
                .payload(payload)
                .entityId(questionId)
                .build();
    }

    public static OutBoxEvent toQuestionLikeCountUpdatedEvent(Long questionId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.QUESTION_LIKE_COUNT_UPDATED)
                .payload(payload)
                .entityId(questionId)
                .build();
    }

    public static OutBoxEvent toAnswerLikeCountUpdatedEvent(Long answerId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.ANSWER_LIKE_COUNT_UPDATED)
                .payload(payload)
                .entityId(answerId)
                .build();
    }

    public static OutBoxEvent toQuestionAnswerCountUpdatedEvent(Long questionId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.QUESTION_ANSWER_COUNT_UPDATED)
                .payload(payload)
                .entityId(questionId)
                .build();
    }

    public static OutBoxEvent toAnswerCommentCountUpdatedEvent(Long answerId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.ANSWER_COMMENT_COUNT_UPDATED)
                .payload(payload)
                .entityId(answerId)
                .build();
    }

    public static OutBoxEvent toCommentCommentCountUpdatedEvent(Long commentId, String payload) {
        return OutBoxEvent.builder()
                .eventType(EventType.COMMENT_COMMENT_COUNT_UPDATED)
                .payload(payload)
                .entityId(commentId)
                .build();
    }

}
