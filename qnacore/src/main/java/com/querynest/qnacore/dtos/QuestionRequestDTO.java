package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class QuestionRequestDTO {
    String heading;
    String content;
    List<Long> listOfTags;
}
