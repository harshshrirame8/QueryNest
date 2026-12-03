package com.querynest.qnacore.exceptions;

public class UserCannotBeFollowedException extends RuntimeException {
    public UserCannotBeFollowedException(String message) {
        super(message);
    }
}
