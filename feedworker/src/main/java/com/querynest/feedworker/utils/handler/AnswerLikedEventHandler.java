package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.jsons.QuestionAnswerLikedEventJSON;
import com.querynest.feedworker.repositories.AnswerRepository;
import com.querynest.feedworker.repositories.OutBoxRepository;
import com.querynest.feedworker.repositories.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AnswerLikedEventHandler implements EventHandler{
    private final OutBoxRepository outBoxRepository;
    private final AnswerRepository answerRepository;

    @Override
    public String getEventType() {
        return EventType.ANSWER_LIKE_COUNT_UPDATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof QuestionAnswerLikedEventJSON)) throw new UnsupportedEventException("Event Not Supported");
        Long answerId = ((QuestionAnswerLikedEventJSON) eventJSON).getEntityId();
        this.outBoxRepository.deleteByEntityIdAndEventType(answerId, this.getEventType());
        this.answerRepository.setLatestLikeCountForAnswer(answerId);
    }
}
