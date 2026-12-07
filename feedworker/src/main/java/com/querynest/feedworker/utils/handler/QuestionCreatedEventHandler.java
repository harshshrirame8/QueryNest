package com.querynest.feedworker.utils.handler;

import com.querynest.feedworker.adapter.QuestionDocumentAdapter;
import com.querynest.feedworker.entities.UserForFeedWrapper;
import com.querynest.feedworker.entities.documents.QuestionDocument;
import com.querynest.feedworker.entities.feed.FeedEntry;
import com.querynest.feedworker.entities.outbox.EventType;
import com.querynest.feedworker.exceptions.UnsupportedEventException;
import com.querynest.feedworker.jsons.EventJSON;
import com.querynest.feedworker.jsons.QuestionUpdateEventJSON;
import com.querynest.feedworker.repositories.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionCreatedEventHandler implements EventHandler{
    private final QuestionRepository questionRepository;
    private final OutBoxRepository outBoxRepository;
    private final UserRepository userRepository;
    private final FeedEntryRepository feedEntryRepository;
    private final QuestionELSRepository questionELSRepository;

    @Override
    public String getEventType() {
        return EventType.QUESTION_CREATED.name();
    }

    @Override
    @Transactional
    public void handle(EventJSON eventJSON) {
        if(!(eventJSON instanceof QuestionUpdateEventJSON json)) throw new UnsupportedEventException("Event Not Supported");
        this.outBoxRepository.deleteByEntityIdAndEventType(json.getQuestionId(), this.getEventType());
        List<UserForFeedWrapper> followers = this.userRepository.getUserAndTagFollowers(json.getAuthorId(), json.getTagIds());
        List<FeedEntry> feedEntries = new ArrayList<>();
        for (UserForFeedWrapper follower : followers) {
            FeedEntry entry = new FeedEntry();
            entry.setUser(this.userRepository.getReferenceById(follower.getUserId()));
            entry.setQuestion(this.questionRepository.getReferenceById(json.getQuestionId()));
            entry.setViewed(false);
            entry.setFollowsCreator(follower.getFollowsCreator());
            entry.setFollowsTag(follower.getFollowsTag());
            feedEntries.add(entry);
        }
        this.feedEntryRepository.saveAll(feedEntries);

        //Save new content in ElasticSearch
        QuestionDocument questionDocument = QuestionDocumentAdapter.toQuestionDocument(
                json.getAuthorId(),
                json.getQuestionId(),
                json.getHeading(),
                json.getContent(),
                json.getAuthorName()
        );

        this.questionELSRepository.save(questionDocument);
    }
}
