package com.abcd.firstproject.exceptions;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourseNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResponseNotFoundException(ResourseNotFoundException ex){
        String message=ex.getMessage();
        int statuscode=404;
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(message,statuscode));
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> invalidinputs(MethodArgumentNotValidException ex){
        String message= ex.getBindingResult().getFieldError().getDefaultMessage();
        int statuscode=1000;
        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse(message,statuscode));
    }
//    @ExceptionHandler(ConstraintViolationException.class)
//    public ResponseEntity<String> handleConstraintViolationException(ConstraintViolationException ex) {
//
//        String messages = ex.getConstraintViolations()
//                .stream()
//                .map(ConstraintViolation::getMessage)
//                .collect(Collectors.joining(", "));
//
//        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(messages);
//    }


}
