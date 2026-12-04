package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Setter
@AllArgsConstructor
@Getter
public class AnswersForQuestionDTO implements Serializable {
    List<AnswerResponseDTO> answers;
    Long cursorId;
    Long cursorCount;
}
