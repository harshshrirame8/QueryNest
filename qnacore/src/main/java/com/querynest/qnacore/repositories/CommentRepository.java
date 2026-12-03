package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CommentRepository extends JpaRepository<Comment,Long> {

    @Query(value = "SELECT * FROM comments WHERE id = :commentId AND user_id = :authorId", nativeQuery = true)
    Optional<Comment> findByIdAndAuthorId(@Param("commentId") Long commentId, @Param("authorId") Long authorId);

    @Query(value = "SELECT * FROM comments WHERE parent_comment_id= :parentCommentId ORDER BY id DESC  LIMIT :limit", nativeQuery = true)
    List<Comment> findCommentsByParentCommentId(@Param("parentCommentId") Long parentCommentId, Integer limit);

    @Query(value = "SELECT * FROM comments WHERE parent_comment_id= :parentCommentId AND id < :cursorId  ORDER BY id DESC LIMIT :limit ", nativeQuery = true)
    List<Comment> findCommentsByParentCommentId(@Param("parentCommentId") Long parentCommentId, Long cursorId , Integer limit);

}
