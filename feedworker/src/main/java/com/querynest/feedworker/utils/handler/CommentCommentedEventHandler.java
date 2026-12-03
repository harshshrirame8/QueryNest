package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EntityCommentedEventJSON;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.repositories.CommentRepository;
import com.querynest.feedworker.repositories.OutBoxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentCommentedEventHandler implements EventHandler{
    private final OutBoxRepository outBoxRepository;
    private final CommentRepository commentRepository;

    @Override
    public String getEventType() {
        return EventType.COMMENT_COMMENT_COUNT_UPDATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof EntityCommentedEventJSON)) throw new UnsupportedEventException("Unsupported Event");
        Long commentId = ((EntityCommentedEventJSON) eventJSON).getEntityId();
        this.outBoxRepository.deleteByEntityIdAndEventType(commentId, this.getEventType());
        this.commentRepository.setLatestCommentCountForAnswer(commentId);
    }
}
