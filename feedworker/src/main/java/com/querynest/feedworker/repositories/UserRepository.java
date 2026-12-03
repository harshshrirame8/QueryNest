package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value =
            """
            SELECT follower_id FROM user_followers WHERE user_id = :userId
            UNION
            SELECT user_id FROM tag_followers WHERE tag_id IN (:tags)
            """,
            nativeQuery = true)
    List<Long> getUserAndTagFollowers(Long userId, List<Long> tags);
}
