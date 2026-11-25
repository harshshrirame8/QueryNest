package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@AllArgsConstructor
public class AnswersForQuestionDTO {
    List<AnswerResponseDTO> answers;
    Long cursorId;
    Long cursorCount;
}
