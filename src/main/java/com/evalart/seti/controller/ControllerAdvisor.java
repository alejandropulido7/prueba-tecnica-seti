package com.evalart.seti.controller;

import com.evalart.seti.model.BussinessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ControllerAdvisor {

    @ExceptionHandler(BussinessException.class)
    public ResponseEntity<String> exceptionBusinessHandler(BussinessException bussinessException){

        return ResponseEntity.internalServerError().body(bussinessException.getMessage());
    }
}
