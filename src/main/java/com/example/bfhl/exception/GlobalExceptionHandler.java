package com.example.bfhl.exception;

import com.example.bfhl.model.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBad(BadRequestException ex) {
        return ResponseEntity.status(400)
                .body(new ErrorResponse(ex.getMessage()));
    }

//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
//        return ResponseEntity.status(500)
//                .body(new ErrorResponse("Internal server error"));
//    }
}
