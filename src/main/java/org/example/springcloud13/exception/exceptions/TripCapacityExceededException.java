package org.example.springcloud13.exception.exceptions;

public class TripCapacityExceededException extends RuntimeException {
    public TripCapacityExceededException(String message) {
        super(message);
    }
}
