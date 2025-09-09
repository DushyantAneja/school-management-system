package com.interview.assignment.school_management.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler{

    @org.springframework.web.bind.annotation.ExceptionHandler
    public ResponseEntity<String, String> handleRuntimeException()
//    ResourceAlreadyExistException existException(String msg){
//        super(msg);
//    }
}
