package org.example.springcloud13.exception;

import org.example.springcloud13.exception.exceptions.DuplicatePassengerTripException;
import org.example.springcloud13.exception.exceptions.EntityNotFound;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(EntityNotFound.class)
    public ResponseEntity<CustomError> handleResourceNotFoundException(EntityNotFound ex) {
        return new ResponseEntity<>(CustomError.builder().httpCode(404).message(ex.getMessage()).build(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DuplicatePassengerTripException.class)
    public ResponseEntity<CustomError> handleDuplicatePassengerTripException(DuplicatePassengerTripException ex) {
        return new ResponseEntity<>(CustomError.builder().httpCode(409).message(ex.getMessage()).build(), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<CustomError> handleException(Exception ex){
        return new ResponseEntity<>(CustomError.builder().httpCode(500).message(ex.getMessage()).build(), HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
