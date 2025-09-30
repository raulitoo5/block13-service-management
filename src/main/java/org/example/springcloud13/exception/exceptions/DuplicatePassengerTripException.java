package org.example.springcloud13.exception.exceptions;

public class DuplicatePassengerTripException extends RuntimeException {
    public DuplicatePassengerTripException(String message) {
        super(message);
    }
}
