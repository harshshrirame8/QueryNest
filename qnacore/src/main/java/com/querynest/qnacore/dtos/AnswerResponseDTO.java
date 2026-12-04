package com.querynest.qnacore.dtos;

import lombok.*;

import java.io.Serializable;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class AnswerResponseDTO implements Serializable {
    private Long id;
    private String content;
    private Long questionId;
    private Long likeCount;
    private Long commentCount;
    private Long authorId;
    private String authorName;
    private Instant createdAt;
    private  Instant updatedAt;
}
