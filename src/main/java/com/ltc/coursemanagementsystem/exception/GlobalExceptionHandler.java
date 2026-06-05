package com.ltc.coursemanagementsystem.exception;

import com.ltc.coursemanagementsystem.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(err ->
                errors.put(err.getField(), err.getDefaultMessage())
        );

        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(CourseNotFoundException.class)
//    ErrorResponse courseNotFoundHandler(CourseNotFoundException ex) {
//        ErrorResponse errorResponse = new ErrorResponse();
//
//        errorResponse.setMessage(ex.getMessage());
//        errorResponse.setStatusCode(HttpStatus.NOT_FOUND.value());
//        errorResponse.setCreatedAt(LocalDateTime.now());
//
//        return errorResponse;
//    }
    ErrorResponse handleCourseNotFound(CourseNotFoundException ex) {
        ErrorResponse error = ErrorResponse.builder()
                .message(ex.getMessage())
                .statusCode(HttpStatus.ACCEPTED.value())
                .createdAt(LocalDateTime.now())
                .build();

        return error;
    }

    /*
    message : Xahish edirem adinizi duzgun daxil edin
    statusCode : 320
    createdAt : 26.05.2026 : 10:36:48
     */

}
