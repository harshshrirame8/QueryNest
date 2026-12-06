package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.adapter.QuestionDocumentAdapter;
import com.querynest.feedworker.entities.documents.QuestionDocument;
import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.jsons.QuestionUpdateEventJSON;
import com.querynest.feedworker.repositories.OutBoxRepository;
import com.querynest.feedworker.repositories.QuestionELSRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class QuestionUpdatedEventHandler implements EventHandler{
    private final QuestionELSRepository questionELSRepository;
    private final OutBoxRepository outBoxRepository;

    @Override
    public String getEventType() {
        return EventType.QUESTION_UPDATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof QuestionUpdateEventJSON json)) throw new UnsupportedEventException("Event Not Supported");
        this.outBoxRepository.deleteByEntityIdAndEventType(json.getQuestionId(), this.getEventType());
        QuestionDocument document = QuestionDocumentAdapter.toQuestionDocument(
                json.getAuthorId(),
                json.getQuestionId(),
                json.getHeading(),
                json.getContent(),
                json.getAuthorName()
        );
        this.questionELSRepository.save(document);
    }
}
