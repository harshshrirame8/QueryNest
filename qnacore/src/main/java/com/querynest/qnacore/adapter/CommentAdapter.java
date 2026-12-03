package com.querynest.qnacore.adapter;

import com.querynest.qnacore.dtos.CommentRequestDTO;
import com.querynest.qnacore.dtos.CommentResponseDTO;
import com.querynest.qnacore.entities.Answer;
import com.querynest.qnacore.entities.Comment;
import com.querynest.qnacore.entities.User;

public class CommentAdapter {
    public static Comment toCommentEntity(CommentRequestDTO commentRequestDTO, Answer answer, Comment parentComment, User user) {
        Comment comment = new Comment();
        comment.setAnswer(answer);
        comment.setParentComment(parentComment);
        comment.setContent(commentRequestDTO.getContent());
        comment.setUser(user);
        return comment;
    }

    public static CommentResponseDTO toCommentResponseDTO(Comment comment, Long answerId, Long parentCommentId){
        CommentResponseDTO commentResponseDTO = new CommentResponseDTO();
        commentResponseDTO.setId(comment.getId());
        commentResponseDTO.setContent(comment.getContent());
        commentResponseDTO.setAuthorId(comment.getUser().getId());
        commentResponseDTO.setAuthorName(comment.getUser().getUsername());
        commentResponseDTO.setCreatedAt(comment.getCreatedAt());
        commentResponseDTO.setUpdatedAt(comment.getUpdatedAt());
        commentResponseDTO.setAnswerId(answerId);
        commentResponseDTO.setCommentCount(comment.getCommentCount());
        if(parentCommentId != null) commentResponseDTO.setParentCommentId(parentCommentId);
        return commentResponseDTO;
    }

}
