package com.querynest.qnacore.services;

import com.querynest.qnacore.entities.feed.FeedEntry;
import com.querynest.qnacore.exceptions.QuestionCannotBeViewedException;
import com.querynest.qnacore.repositories.FeedRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {
    FeedRepository feedRepository;
    public FeedService(FeedRepository feedRepository) {
        this.feedRepository = feedRepository;
    }

    public void markQuestionAsViewed(Long userId, Long questionId) {
        List<FeedEntry> entries = feedRepository.findByQuestionIdAndUserId(questionId, userId);
        if(entries.isEmpty()) throw new QuestionCannotBeViewedException("Question  cannot be marked as viewed for user");
        FeedEntry entry = entries.getFirst();
        entry.setViewed(true);
        feedRepository.save(entry);
    }
}
