package com.querynest.qnacore.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
public class CommentsForAnswerCommentResponseDTO {
    List<CommentResponseDTO> comments;
    Long cursorId;
}
