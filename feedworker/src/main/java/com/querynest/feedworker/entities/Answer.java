package com.querynest.feedworker.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "answers")
@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class Answer extends BaseEntity {

    @Column(length = 10000)
    private String content;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Question question;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column
    @ColumnDefault("0")
    private Long commentCount;

    @Column
    @ColumnDefault("0")
    private Long likeCount;

}
