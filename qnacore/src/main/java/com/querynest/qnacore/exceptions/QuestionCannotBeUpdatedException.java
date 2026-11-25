package com.querynest.qnacore.exceptions;

public class QuestionCannotBeUpdatedException extends RuntimeException {
    public QuestionCannotBeUpdatedException() {
        super("Question cannot be updated");
    }
}
