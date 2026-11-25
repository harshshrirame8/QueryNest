package com.querynest.qnacore.exceptions.handler;

import com.querynest.qnacore.dtos.GenericResponseDTO;
import com.querynest.qnacore.exceptions.QuestionCannotBeDeletedException;
import com.querynest.qnacore.exceptions.QuestionCannotBeUpdatedException;
import com.querynest.qnacore.exceptions.QuestionNotFoundException;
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

}
