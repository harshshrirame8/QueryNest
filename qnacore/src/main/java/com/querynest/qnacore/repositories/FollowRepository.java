package com.querynest.qnacore.repositories;

import com.querynest.qnacore.entities.UserFollower;
import com.querynest.qnacore.entities.UserFollowerId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface FollowRepository extends JpaRepository<UserFollower, UserFollowerId> {

    @Modifying
    @Query(value = "INSERT INTO user_followers (follower_id, user_id) VALUES (:followerId, :followeeId)", nativeQuery = true)
    @Transactional
    void followUser(@Param("followerId") Long followerId, @Param("followeeId") Long followeeId);

    @Modifying
    @Query(value = "INSERT INTO tag_followers (user_id, tag_id) VALUES (:followerId, :tagId)", nativeQuery = true)
    @Transactional
    void followTag(@Param("followerId") Long followerId, @Param("tagId") Long tagId);

    @Modifying
    @Query(value = "DELETE FROM user_followers WHERE follower_id = :followerId AND user_id = :followeeId", nativeQuery = true)
    @Transactional
    int unfollowUser(@Param("followerId") Long followerId, @Param("followeeId") Long followeeId);

    @Modifying
    @Query(value = "DELETE FROM tag_followers WHERE user_id = :followerId AND tag_id = :tagId", nativeQuery = true)
    @Transactional
    int unfollowTag(@Param("followerId") Long followerId, @Param("tagId") Long tagId);
}
