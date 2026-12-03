package com.querynest.qnacore.exceptions;

public class CommentCannotBeDeletedException extends RuntimeException {
    public CommentCannotBeDeletedException(String message) {
        super(message);
    }
}
