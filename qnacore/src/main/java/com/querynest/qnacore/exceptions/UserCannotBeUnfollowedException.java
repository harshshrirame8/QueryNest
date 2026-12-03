package com.querynest.qnacore.exceptions;

public class UserCannotBeUnfollowedException extends RuntimeException {
    public UserCannotBeUnfollowedException(String message) {
        super(message);
    }
}
