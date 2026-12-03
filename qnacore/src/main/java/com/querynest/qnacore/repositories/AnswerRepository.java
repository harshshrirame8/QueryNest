package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Comment;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AnswerRepository extends JpaRepository<Answer, Long> {
    @Query(
        value = "SELECT * FROM answers where id=:id and user_id=:authorId",
        nativeQuery = true
    )
    Optional<Answer> findByIdAndAuthorId(@Param("id") Long id, @Param("authorId") Long authorId);

    @Query(value = "SELECT * FROM comments WHERE answer_id = :answerId AND id < :cursorId AND parent_comment_id IS NULL ORDER BY id DESC LIMIT :limit", nativeQuery = true)
    List<Comment> findCommentsByAnswerId(@NonNull Long answerId, @NonNull Long cursorId, @NonNull Integer limit);

    @Query(value = "SELECT * FROM comments WHERE answer_id = :answerId AND parent_comment_id IS NULL ORDER BY id DESC LIMIT :limit", nativeQuery = true)
    List<Comment> findCommentsByAnswerId(@NonNull Long answerId, @NonNull Integer limit);
}
