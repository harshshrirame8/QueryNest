package com.querynest.feedworker.exceptions;

public class UnsupportedEventException extends RuntimeException {
    public UnsupportedEventException(String message) {
        super(message);
    }
}
