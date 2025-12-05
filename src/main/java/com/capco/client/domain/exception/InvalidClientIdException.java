package com.capco.client.domain.exception;

public class InvalidClientIdException extends RuntimeException {
    public InvalidClientIdException(String message) {
        super(message);
    }
}
