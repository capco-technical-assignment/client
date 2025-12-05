package com.capco.client.adapter.inbound.exceptionHandler;

import com.capco.client.adapter.inbound.controller.AuthController;
import com.capco.client.adapter.inbound.model.response.ExceptionResponse;
import com.capco.client.domain.exception.JwtTokenGenerationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.Arrays;

@Slf4j
@ControllerAdvice(basePackageClasses = {AuthController.class})
public class AuthExceptionHandler {

    @ExceptionHandler(exception = {JwtTokenGenerationException.class})
    public ResponseEntity<ExceptionResponse> handleJwtTokenGenerationException(JwtTokenGenerationException e) {
        log.error("Exception: {}, message: {}", e.getClass().getName(), e.getLocalizedMessage());
        log.error("Exception: {} stacktrace: {}", e.getClass().getName(), Arrays.toString(e.getStackTrace()));
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ExceptionResponse(e.getMessage()));
    }
}
