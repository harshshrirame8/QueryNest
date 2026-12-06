package com.querynest.feedworker.entities.outbox;

import com.querynest.feedworker.jsons.EntityCommentedEventJSON;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.jsons.QuestionAnswerLikedEventJSON;
import com.querynest.feedworker.jsons.QuestionUpdateEventJSON;
import lombok.Getter;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

@Getter
public enum EventType {
    QUESTION_CREATED(QuestionUpdateEventJSON.class),
    QUESTION_UPDATED(QuestionUpdateEventJSON.class),
    QUESTION_DELETED(QuestionUpdateEventJSON.class),
    QUESTION_LIKE_COUNT_UPDATED(QuestionAnswerLikedEventJSON.class),
    QUESTION_ANSWER_COUNT_UPDATED(EntityCommentedEventJSON.class),
    ANSWER_LIKE_COUNT_UPDATED(QuestionAnswerLikedEventJSON.class),
    ANSWER_COMMENT_COUNT_UPDATED(EntityCommentedEventJSON.class),
    COMMENT_COMMENT_COUNT_UPDATED(EntityCommentedEventJSON.class);

    private final Class<? extends EventJSON> payloadClass;

    EventType(Class<? extends EventJSON> payloadClass) {
        this.payloadClass = payloadClass;
    }

    public EventJSON parse(String rawJson, ObjectMapper mapper) throws JacksonException {
        return mapper.readValue(rawJson, this.payloadClass);
    }
}