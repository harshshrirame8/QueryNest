package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.AnswerLike;
import com.querynest.qnacore.entities.AnswerLikeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface LikeRepository extends JpaRepository<AnswerLike, AnswerLikeId>{

    @Query(value = "INSERT INTO answer_likes (answer_id, user_id) VALUES (:answerId, :userId)", nativeQuery = true)
    void insertLikeForAnswer(@Param("answerId") Long answerId, @Param("userId") Long userId);

    @Query(value = "INSERT INTO question_likes (question_id, user_id) VALUES (:questionId, :userId)", nativeQuery = true)
    void insertLikeForQuestion(@Param("questionId") Long questionId, @Param("userId") Long userId);

    @Query(value = "DELETE FROM answer_likes WHERE answer_id = :answerId AND user_id = :userId", nativeQuery = true)
    void deleteLikeForAnswer(@Param("answerId") Long answerId, @Param("userId") Long userId);

    @Query(value = "DELETE FROM question_likes WHERE question_id = :questionId AND user_id = :userId", nativeQuery = true)
    void deleteLikeForQuestion(@Param("questionId") Long questionId, @Param("userId") Long userId);
}
