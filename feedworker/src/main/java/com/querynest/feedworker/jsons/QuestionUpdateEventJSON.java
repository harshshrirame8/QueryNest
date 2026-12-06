package com.querynest.feedworker.jsons;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class QuestionUpdateEventJSON extends EventJSON{
    Long questionId;
    String heading;
    String content;
    List<Long> tagIds;
    Long authorId;
    String authorName;
}
