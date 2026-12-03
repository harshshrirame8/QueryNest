package com.querynest.qnacore.exceptions;

public class CommentCannotBeSavedException extends RuntimeException {
    public CommentCannotBeSavedException(String message) {
        super(message);
    }
}
