package com.querynest.qnacore.utils.helpers;

import com.querynest.qnacore.adapter.FeedEntryAdapter;
import com.querynest.qnacore.dtos.QuestionResponseDTO;
import com.querynest.qnacore.entities.feed.FeedEntry;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FeedServiceHelper {
    public List<QuestionResponseDTO> rankAndReturnFeedEntries(List<FeedEntry> feedEntries) {
        feedEntries.sort((entry1, entry2) -> {
            double score1 = getScoreForEntry(entry1);
            double score2 = getScoreForEntry(entry2);
            return Double.compare(score2, score1);
        });

        feedEntries =  feedEntries.subList(0, Math.min(feedEntries.size(), 20));
        return feedEntries.stream()
                .map(FeedEntryAdapter::toQuestionResponseDTO)
                .collect(Collectors.toList());
    }

    public double getScoreForEntry(FeedEntry entry) {
        double relevance = 0.0;
        if(entry.getFollowsCreator()) relevance += 3.0;
        if(entry.getFollowsTag()) relevance += 2.0;

        double timeDecay = 0.0;
        if(entry.getCreatedAt() != null) {
            long ageInHours = (System.currentTimeMillis() - entry.getCreatedAt().toEpochMilli()) / (1000 * 60 * 60);
            timeDecay = Math.pow(Math.E, -1*ageInHours / 48.0);
        }

        double likeable = 0.0;
        if(entry.getQuestion().getLikeCount() != null) {
            likeable = 0.2 * Math.log(entry.getQuestion().getLikeCount() + 1);
        }
        return (relevance+likeable) * timeDecay;
    }
}
