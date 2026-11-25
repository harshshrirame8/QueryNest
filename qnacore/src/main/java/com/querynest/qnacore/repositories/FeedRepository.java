package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.feed.FeedEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedRepository extends JpaRepository<FeedEntry, Long> {
    @Query(
            value = "SELECT * FROM feed_entries WHERE question_id = :questionId AND user_id = :userId",
            nativeQuery = true
    )
    List<FeedEntry> findByQuestionIdAndUserId(long questionId, long userId);

}
