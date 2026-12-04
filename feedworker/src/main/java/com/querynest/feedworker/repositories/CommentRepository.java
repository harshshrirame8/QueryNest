package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Long> {
    @Modifying
    @Query(value = "UPDATE comments SET comment_count = (SELECT COUNT(*) FROM comments WHERE comments.parent_comment_id = :commentId) WHERE id = :commentId", nativeQuery = true)
    void setLatestCommentCountForAnswer(Long commentId);
}
