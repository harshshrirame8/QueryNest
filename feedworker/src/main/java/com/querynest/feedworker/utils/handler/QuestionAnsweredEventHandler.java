package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EntityCommentedEventJSON;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.repositories.OutBoxRepository;
import com.querynest.feedworker.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class QuestionAnsweredEventHandler implements EventHandler{
    private final OutBoxRepository outBoxRepository;
    private final QuestionRepository questionRepository;

    @Override
    public String getEventType() {
        return EventType.QUESTION_ANSWER_COUNT_UPDATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof EntityCommentedEventJSON)) throw new UnsupportedEventException("Unsupported Event");
        Long questionId = ((EntityCommentedEventJSON) eventJSON).getEntityId();
        this.outBoxRepository.deleteByEntityIdAndEventType(questionId, this.getEventType());
        this.questionRepository.setLatestAnswerCountForQuestion(questionId);
    }
}
