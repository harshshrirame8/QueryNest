package com.querynest.feedworker.entities;


public interface UserForFeedWrapper {
    Long getUserId();
    Boolean getFollowsCreator();
    Boolean getFollowsTag();
}
