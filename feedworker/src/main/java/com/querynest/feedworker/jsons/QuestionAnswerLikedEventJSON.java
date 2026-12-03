package com.querynest.feedworker.jsons;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class QuestionAnswerLikedEventJSON extends EventJSON{
    String entityType;
    Long entityId;
}
