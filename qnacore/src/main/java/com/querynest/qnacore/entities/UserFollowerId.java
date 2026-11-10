package com.querynest.qnacore.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
public class UserFollowerId implements Serializable {

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "follower_id")
    private Long followerId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        UserFollowerId that = (UserFollowerId) o;

        if (!userId.equals(that.userId)) return false;
        return followerId.equals(that.followerId);
    }

    @Override
    public int hashCode() {
        int result = userId.hashCode();
        result = 31 * result + followerId.hashCode();
        return result;
    }
}
