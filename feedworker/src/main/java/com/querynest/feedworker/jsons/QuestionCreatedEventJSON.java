package com.querynest.feedworker.jsons;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class QuestionCreatedEventJSON extends EventJSON{
    Long questionId;
    List<Long> tagIds;
    Long authorId;

}
