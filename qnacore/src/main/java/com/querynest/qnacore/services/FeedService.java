package com.querynest.qnacore.services;

import com.querynest.qnacore.entities.feed.FeedEntry;
import com.querynest.qnacore.repositories.FeedRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {
    FeedRepository feedRepository;
    public FeedService(FeedRepository feedRepository) {
        this.feedRepository = feedRepository;
    }

    public Boolean markQuestionAsViewed(Long userId, Long questionId) {
        List<FeedEntry> entries = feedRepository.findByQuestionIdAndUserId(questionId, userId);
        if(entries.isEmpty()) return false;
        FeedEntry entry = entries.getFirst();
        entry.setViewed(true);
        feedRepository.save(entry);
        return true;
    }
}
