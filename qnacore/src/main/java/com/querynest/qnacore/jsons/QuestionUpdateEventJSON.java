package com.querynest.qnacore.jsons;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class QuestionUpdateEventJSON {
    Long questionId;
    String heading;
    String content;
    List<Long> tagIds;
    Long authorId;
    String authorName;
}
