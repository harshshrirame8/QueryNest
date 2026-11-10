package com.querynest.feedworker.entities.feed;

import com.querynest.feedworker.entities.Question;
import com.querynest.feedworker.entities.User;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

@Entity
@Table(name = "feed_entries")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@Builder
public class FeedEntry {

    @EmbeddedId
    private FeedEntryId id;

    @MapsId("questionId")
    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Question question;

    @MapsId("userId")
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column
    @ColumnDefault("false")
    private Boolean viewed;

    @Column(nullable = false, updatable = false)
    @CreatedDate
    private Instant createdAt;
}
