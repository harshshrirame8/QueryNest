package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CommentsForAnswerCommentResponseDTO implements Serializable {
    List<CommentResponseDTO> comments;
    Long cursorId;
}
