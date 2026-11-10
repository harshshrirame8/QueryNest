package com.querynest.qnacore.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tag_followers")
@Getter
@Setter
public class TagFollower {
    @EmbeddedId
    private TagFollowerId id;

    @MapsId("tagId")
    @ManyToOne
    @JoinColumn(name = "tag_id", updatable = false)
    private Tag tag;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id", updatable = false)
    private User user;
}
