package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class CommentResponseDTO {
    private Long id;
    private String content;
    private Long answerId;
    private Long parentCommentId;
    private Long authorId;
    private String authorName;
    private Instant createdAt;
    private  Instant updatedAt;
}
