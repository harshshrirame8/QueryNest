package com.querynest.qnacore.exceptions;

public class QuestionCannotBeSavedException extends RuntimeException {
    public QuestionCannotBeSavedException(String message) {
        super(message);
    }
}
