package com.querynest.qnacore.dtos;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CommentResponseDTO {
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
