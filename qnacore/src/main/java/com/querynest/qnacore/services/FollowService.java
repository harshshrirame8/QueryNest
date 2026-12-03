package com.querynest.qnacore.services;

import com.querynest.qnacore.exceptions.TagCannotBeFollowedException;
import com.querynest.qnacore.exceptions.TagCannotBeUnfollowedException;
import com.querynest.qnacore.exceptions.UserCannotBeFollowedException;
import com.querynest.qnacore.exceptions.UserCannotBeUnfollowedException;
import com.querynest.qnacore.repositories.FollowRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

@Service
public class FollowService {
    FollowRepository followRepository;

    public FollowService(FollowRepository followRepository) {
        this.followRepository = followRepository;
    }

    public void followUser(Long followerId, Long followeeId) {
        try{
            this.followRepository.followUser(followerId, followeeId);
        } catch (DataIntegrityViolationException e) {
            throw new UserCannotBeFollowedException("User " + followeeId + " cannot be followed");
        }
    }

    public void followTag(Long followerId, Long tagId) {
        try{
            this.followRepository.followTag(followerId, tagId);
        } catch (DataIntegrityViolationException e) {
            throw new TagCannotBeFollowedException("Tag " + tagId + " cannot be followed");
        }
    }

    public void unfollowUser(Long followerId, Long followeeId) {
        try{
            int rowsAffected = this.followRepository.unfollowUser(followerId, followeeId);
            if (rowsAffected == 0) {
                throw new UserCannotBeUnfollowedException("User " + followeeId + " is not being followed");
            }
        } catch (DataAccessException e) {
            throw new UserCannotBeUnfollowedException("User " + followeeId + " cannot be unfollowed");
        }
    }

    public void unfollowTag(Long followerId, Long tagId) {
        try{
            int rowsAffected = this.followRepository.unfollowTag(followerId, tagId);
            if (rowsAffected == 0) {
                throw new TagCannotBeUnfollowedException("Tag " + tagId + " is not being followed");
            }
        } catch (DataAccessException e) {
            throw new TagCannotBeUnfollowedException("Tag " + tagId + " cannot be unfollowed");
        }
    }

}
