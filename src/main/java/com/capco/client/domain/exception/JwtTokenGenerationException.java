package com.capco.client.domain.exception;

public class JwtTokenGenerationException extends RuntimeException {

    public JwtTokenGenerationException(String errorMessage, Exception exp) {
        super(errorMessage, exp);
    }
}
