package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class QuestionSearchResponseDTO {
    Long id;
    Long authorId;
    String authorName;
    String heading;
    String content;
}
