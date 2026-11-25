package com.querynest.qnacore.exceptions;

public class QuestionCannotBeDeletedException extends RuntimeException {
    public QuestionCannotBeDeletedException() {
        super("Question cannot be deleted");
    }
}
