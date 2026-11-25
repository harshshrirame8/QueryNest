package com.querynest.qnacore.dtos;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class QuestionAnswerLikedEventJSON {
    String entityType;
    Long entityId;
}
