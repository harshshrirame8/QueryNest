package com.querynest.qnacore.jsons;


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
