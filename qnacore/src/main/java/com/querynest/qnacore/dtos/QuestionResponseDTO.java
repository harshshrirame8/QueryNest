package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class QuestionResponseDTO implements Serializable {
    private Long id;
    private String heading;
    private String content;
    private Long authorId;
    private String authorName;
    private Long answerCount;
    private List<Long> tagIds;
    private Long likeCount;
    private Instant createdAt;
    private Instant updatedAt;
}
