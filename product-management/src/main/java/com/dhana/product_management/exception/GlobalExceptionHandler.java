package com.dhana.product_management.exception;

import com.dhana.product_management.dto.GenericResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;


@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            ResourceNotfoundException.class)
    @ResponseStatus(
            HttpStatus.NOT_FOUND)

    public GenericResponse<Object>
    handleResourceNotFound(
            ResourceNotfoundException ex){
        return GenericResponse
                .<Object>builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .build();
    }

    @ExceptionHandler(
            MethodArgumentNotValidException.class)
    @ResponseStatus(
            HttpStatus.BAD_REQUEST)
    public GenericResponse<Object>
    handleValidationException(
            MethodArgumentNotValidException ex){
        String message =
                ex.getBindingResult()
                        .getFieldErrors()
                        .stream()
                        .map(error ->
                                error.getField()
                        + ":"
                        +error.getDefaultMessage())
                        .collect(
                                    Collectors.joining(", "));

        return GenericResponse
                .<Object>builder()
                .success(false)
                .message(message)
                .data(null)
                .build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(
            HttpStatus.INTERNAL_SERVER_ERROR)
    public GenericResponse<Object>
    handleException(
            Exception ex){
        return GenericResponse
                .<Object>builder()
                .success(false)
                .message(ex.getMessage())
                .data(null)
                .build();
    }
}
