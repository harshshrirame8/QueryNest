package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.feed.FeedEntry;
import com.querynest.qnacore.entities.feed.FeedEntryId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedRepository extends JpaRepository<FeedEntry, FeedEntryId> {
    @Query(
            value = "SELECT * FROM feed_entries WHERE question_id = :questionId AND user_id = :userId",
            nativeQuery = true
    )
    List<FeedEntry> findByQuestionIdAndUserId(long questionId, long userId);

    List<FeedEntry> findTop100ByUser_IdAndViewedFalseOrderByCreatedAtDesc(Long userId);

}
