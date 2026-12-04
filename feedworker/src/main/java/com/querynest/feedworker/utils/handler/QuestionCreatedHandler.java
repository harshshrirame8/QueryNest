package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.entities.feed.FeedEntry;
import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.jsons.QuestionAnswerLikedEventJSON;
import com.querynest.feedworker.jsons.QuestionCreatedEventJSON;
import com.querynest.feedworker.repositories.FeedEntryRepository;
import com.querynest.feedworker.repositories.OutBoxRepository;
import com.querynest.feedworker.repositories.QuestionRepository;
import com.querynest.feedworker.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionCreatedHandler implements EventHandler{
    private final QuestionRepository questionRepository;
    private final OutBoxRepository outBoxRepository;
    private final UserRepository userRepository;
    private final FeedEntryRepository feedEntryRepository;

    @Override
    public String getEventType() {
        return EventType.QUESTION_CREATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof QuestionCreatedEventJSON)) throw new UnsupportedEventException("Event Not Supported");
        Long questionId = ((QuestionCreatedEventJSON) eventJSON).getQuestionId();
        Long authorId = ((QuestionCreatedEventJSON) eventJSON).getAuthorId();
        List<Long> tagIds = ((QuestionCreatedEventJSON) eventJSON).getTagIds();
        this.outBoxRepository.deleteByEntityIdAndEventType(questionId, this.getEventType());
        List<Long> followers = this.userRepository.getUserAndTagFollowers(authorId, tagIds);
        List<FeedEntry> feedEntries = new ArrayList<>();
        for (Long follower : followers) {
            FeedEntry entry = new FeedEntry();
            entry.setUser(this.userRepository.getReferenceById(follower));
            entry.setQuestion(this.questionRepository.getReferenceById(questionId));
            entry.setViewed(false);
            feedEntries.add(entry);
        }
        this.feedEntryRepository.saveAll(feedEntries);
    }
}
