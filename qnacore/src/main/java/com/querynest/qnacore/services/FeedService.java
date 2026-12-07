package com.querynest.qnacore.services;

import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.entities.feed.FeedEntry;
import com.querynest.qnacore.exceptions.QuestionCannotBeViewedException;
import com.querynest.qnacore.repositories.FeedRepository;
import com.querynest.qnacore.utils.helpers.FeedServiceHelper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedService {
    FeedRepository feedRepository;
    FeedServiceHelper feedServiceHelper;

    public FeedService(FeedRepository feedRepository, FeedServiceHelper feedServiceHelper) {
        this.feedRepository = feedRepository;
        this.feedServiceHelper = feedServiceHelper;
    }

    public void markQuestionAsViewed(Long userId, Long questionId) {
        List<FeedEntry> entries = feedRepository.findByQuestionIdAndUserId(questionId, userId);
        if(entries.isEmpty()) throw new QuestionCannotBeViewedException("Question  cannot be marked as viewed for user");
        FeedEntry entry = entries.getFirst();
        entry.setViewed(true);
        feedRepository.save(entry);
    }

    public List<QuestionResponseDTO> getFeedForUser(Long userId) {
        List<FeedEntry> feedEntries = this.feedRepository.findTop100ByUser_IdAndViewedFalseOrderByCreatedAtDesc(userId);
        return this.feedServiceHelper.rankAndReturnFeedEntries(feedEntries);
    }
}
