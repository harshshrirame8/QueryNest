package com.querynest.qnacore.exceptions.handler;

import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(QuestionNotFoundException.class)
    public ResponseEntity<GenericResponseDTO> handleQuestionNotFoundException(QuestionNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponseDTO(HttpStatus.NOT_FOUND.value(), "Question not found"));
    }
    @ExceptionHandler(QuestionCannotBeUpdatedException.class)
    public ResponseEntity<GenericResponseDTO> handleQuestionCannotBeUpdatedException(QuestionCannotBeUpdatedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new GenericResponseDTO(HttpStatus.FORBIDDEN.value(), "Question cannot be updated"));
    }
    @ExceptionHandler(QuestionCannotBeDeletedException.class)
    public ResponseEntity<GenericResponseDTO> handleQuestionCannotBeDeletedException(QuestionCannotBeDeletedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(new GenericResponseDTO(HttpStatus.FORBIDDEN.value(), "Question cannot be deleted"));
    }
    @ExceptionHandler(TagCannotBeFollowedException.class)
    public ResponseEntity<GenericResponseDTO> handleTagCannotBeFollowedException(TagCannotBeFollowedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(TagCannotBeUnfollowedException.class)
    public ResponseEntity<GenericResponseDTO> handleTagCannotBeUnfollowedException(TagCannotBeUnfollowedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(UserCannotBeFollowedException.class)
    public ResponseEntity<GenericResponseDTO> handleUserCannotBeFollowedException(UserCannotBeFollowedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(UserCannotBeUnfollowedException.class)
    public ResponseEntity<GenericResponseDTO> handleUserCannotBeUnfollowedException(UserCannotBeUnfollowedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(AnswerCannotBeSavedException.class)
    public ResponseEntity<GenericResponseDTO> handleAnswerCannotBeSavedException(AnswerCannotBeSavedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(AnswerNotFoundException.class)
    public ResponseEntity<GenericResponseDTO> handleAnswerNotFoundException(AnswerNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponseDTO(HttpStatus.NOT_FOUND.value(), "Answer not found"));
    }
    @ExceptionHandler(CommentCannotBeDeletedException.class)
    public ResponseEntity<GenericResponseDTO> handleCommentCannotBeDeletedException(CommentCannotBeDeletedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(CommentCannotBeSavedException.class)
    public ResponseEntity<GenericResponseDTO> handleCommentCannotBeSavedException(CommentCannotBeSavedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(CommentNotFoundException.class)
    public ResponseEntity<GenericResponseDTO> handleCommentNotFoundException(CommentNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new GenericResponseDTO(HttpStatus.NOT_FOUND.value(), "Comment not found"));
    }
    @ExceptionHandler(QuestionCannotBeSavedException.class)
    public ResponseEntity<GenericResponseDTO> handleQuestionCannotBeSavedException(QuestionCannotBeSavedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(LikeFailedException.class)
    public ResponseEntity<GenericResponseDTO> handleLikeFailedException(LikeFailedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
    @ExceptionHandler(DislikeFailedException.class)
    public ResponseEntity<GenericResponseDTO> handleDislikeFailedException(DislikeFailedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponseDTO(HttpStatus.BAD_REQUEST.value(), ex.getMessage()));
    }
}
