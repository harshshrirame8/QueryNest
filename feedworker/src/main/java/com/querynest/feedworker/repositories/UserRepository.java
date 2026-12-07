package com.querynest.feedworker.repositories;

import com.querynest.feedworker.entities.User;
import com.querynest.feedworker.entities.UserForFeedWrapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = """
                    SELECT follower_id AS userId,
                           BOOL_OR(creator_match) AS followsCreator,
                           BOOL_OR(tag_match) AS followsTag
                    FROM (
                        SELECT follower_id, TRUE AS creator_match, FALSE AS tag_match
                        FROM user_followers
                        WHERE user_id = :userId
                
                        UNION ALL
                
                        SELECT user_id AS follower_id, FALSE AS creator_match, TRUE AS tag_match
                        FROM tag_followers
                        WHERE tag_id IN (:tags)
                    ) AS recipients
                    GROUP BY follower_id
                   """
            ,
            nativeQuery = true)
    List<UserForFeedWrapper> getUserAndTagFollowers(Long userId, List<Long> tags);
}
