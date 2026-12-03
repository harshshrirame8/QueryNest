package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Question;
import com.querynest.qnacore.entities.User;
import org.jspecify.annotations.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    Optional<Question> findById(@NonNull Long id);
    List<Question> findAllById(@NonNull Iterable<Long> ids);

    @Query(nativeQuery = true, value = "SELECT * FROM questions WHERE user_id = :authorId AND id = :id")
    Optional<Question> findByIdAndAuthorId(@NonNull Long id, @NonNull Long authorId);

    @Query(value = "SELECT * FROM answers WHERE question_id = :questionId AND id < :cursorId AND like_count <= :cursorCount ORDER BY like_count DESC, id DESC LIMIT :limit", nativeQuery = true)
    List<Answer> findAnswersByQuestionId(@NonNull Long questionId, @NonNull Long cursorId, @NonNull Long cursorCount, @NonNull Integer limit);

    @Query(value = "SELECT * FROM answers WHERE question_id = :questionId ORDER BY like_count DESC, id DESC LIMIT :limit", nativeQuery = true)
    List<Answer> findAnswersByQuestionId(@NonNull Long questionId, @NonNull Integer limit);
}
