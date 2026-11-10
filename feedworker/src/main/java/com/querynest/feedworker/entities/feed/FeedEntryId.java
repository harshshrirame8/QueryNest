package com.querynest.feedworker.entities.feed;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Embeddable
@Getter
@Setter
@AllArgsConstructor
@EqualsAndHashCode
public class FeedEntryId implements Serializable {
    @Column(name = "question_id")
    private Long questionId;

    @Column(name = "user_id")
    private Long userId;
}
