package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.Answer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    @Modifying
    @Query(value = "UPDATE answers SET comment_count = (SELECT COUNT(*) FROM comments WHERE comments.answer_id = :answerId) WHERE id = :answerId", nativeQuery = true)
    void setLatestCommentCountForAnswer(Long answerId);

    @Modifying
    @Query(value = "UPDATE answers SET like_count = (SELECT COUNT(*) FROM answer_likes WHERE answer_likes.answer_id = :answerId) WHERE id = :answerId", nativeQuery = true)
    void setLatestLikeCountForAnswer(Long answerId);
}
