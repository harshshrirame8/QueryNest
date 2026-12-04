package com.querynest.qnacore.exceptions;

public class QuestionCannotBeViewedException extends RuntimeException {
    public QuestionCannotBeViewedException(String message) {
        super(message);
    }
}
