package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class QuestionCreatedEventJSON {
    String questionId;
    List<Long> tagIds;
    Long authorId;

}
