package com.store.exceptions;

public class MobileException extends RuntimeException {
    public MobileException(String message) {
        super(message);
    }

    public MobileException(String message, Throwable cause) {
        super(message, cause);
    }
}
