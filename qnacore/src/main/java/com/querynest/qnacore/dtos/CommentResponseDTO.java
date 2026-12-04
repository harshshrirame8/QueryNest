package com.querynest.qnacore.dtos;

import lombok.*;

import java.io.Serializable;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommentResponseDTO implements Serializable {
    private Long id;
    private String content;
    private Long commentCount;
    private Long answerId;
    private Long parentCommentId;
    private Long authorId;
    private String authorName;
    private Instant createdAt;
    private  Instant updatedAt;
}
