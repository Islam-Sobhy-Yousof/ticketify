package com.eladly.ticketify.exceptions;


import com.eladly.ticketify.exceptions.qr.QRCodeGenerationFailedException;
import com.eladly.ticketify.exceptions.user.UserNotFoundException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(QRCodeGenerationFailedException.class)
    public ResponseEntity<ErrorResponseDto> handleQRCodeGenerationException(
            QRCodeGenerationFailedException ex
    ){
        log.warn("QRCodeGenerationException: {}", ex.getMessage(), ex);
        ErrorResponseDto error = ErrorResponseDto.builder()
                .error(ex.getMessage())
                .status(INTERNAL_SERVER_ERROR.value())
                .build();

        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(error);
    }


    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponseDto> handleConstraintViolationException(
            ConstraintViolationException ex
    ) {
        log.warn("ConstraintViolationException: {}", ex.getMessage(), ex);

        List<String> errors = ex.getConstraintViolations()
                .stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .toList();

        ErrorResponseDto error = ErrorResponseDto.builder()
                .error(String.join(", ", errors))
                .status(BAD_REQUEST.value())
                .build();

        return ResponseEntity.status(BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex
    ) {
        log.warn("MethodArgumentNotValidException: {}", ex.getMessage(), ex);

        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .toList();

        ErrorResponseDto error = ErrorResponseDto.builder()
                .error(String.join(", ", errors))
                .status(BAD_REQUEST.value())
                .build();

        return ResponseEntity.status(BAD_REQUEST).body(error);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleUserNotFoundException(
            UserNotFoundException ex
    ) {
        log.info("UserNotFoundException: {}", ex.getMessage());

        ErrorResponseDto error = ErrorResponseDto.builder()
                .error(ex.getMessage())
                .status(NOT_FOUND.value())
                .build();

        return ResponseEntity.status(NOT_FOUND).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleException(
            Exception ex
    ){
        log.error("Unhandled exception occurred", ex);

        ErrorResponseDto error = ErrorResponseDto.builder()
                .error("Unknow error occurred")
                .status(INTERNAL_SERVER_ERROR.value())
                .build();

        return ResponseEntity.status(INTERNAL_SERVER_ERROR).body(error);
    }
}
