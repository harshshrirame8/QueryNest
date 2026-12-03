package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EntityCommentedEventJSON;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.repositories.AnswerRepository;
import com.querynest.feedworker.repositories.CommentRepository;
import com.querynest.feedworker.repositories.OutBoxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AnswerCommentedEventHandler implements EventHandler{
    private final OutBoxRepository outBoxRepository;
    private final AnswerRepository answerRepository;

    @Override
    public String getEventType() {
        return EventType.ANSWER_COMMENT_COUNT_UPDATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof EntityCommentedEventJSON)) throw new UnsupportedEventException("Unsupported Event");
        Long answerId = ((EntityCommentedEventJSON) eventJSON).getEntityId();
        this.outBoxRepository.deleteByEntityIdAndEventType(answerId, this.getEventType());
        this.answerRepository.setLatestCommentCountForAnswer(answerId);
    }
}
