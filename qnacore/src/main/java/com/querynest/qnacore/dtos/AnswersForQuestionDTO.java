package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@AllArgsConstructor
@Getter
public class AnswersForQuestionDTO {
    List<AnswerResponseDTO> answers;
    Long cursorId;
    Long cursorCount;
}
