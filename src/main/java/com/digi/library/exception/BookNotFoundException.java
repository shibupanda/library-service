package com.digi.library.exception;

/**
 * Exception thrown when a Book resource is not found.
 * <p>
 * Author: Shibu Prasad Panda
 * Date: 2025-09-10
 */
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException() {
        super();
    }

    public BookNotFoundException(String message) {
        super(message);
    }

    public BookNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}

