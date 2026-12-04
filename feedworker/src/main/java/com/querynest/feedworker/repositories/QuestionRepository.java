package com.querynest.feedworker.repositories;


import com.querynest.feedworker.entities.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    @Modifying
    @Query(value = "UPDATE questions SET answer_count = (SELECT COUNT(*) FROM answers WHERE question_id = :questionId) WHERE id = :questionId", nativeQuery = true)
    void setLatestAnswerCountForQuestion(Long questionId);

    @Modifying
    @Query(value = "UPDATE questions SET like_count = (SELECT COUNT(*) FROM question_likes WHERE question_id = :questionId) WHERE id = :questionId", nativeQuery = true)
    void setLatestLikeCountForQuestion(Long questionId);
}
