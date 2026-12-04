package edu.practice.airport.exception;

public class DuplicateFlightException extends RuntimeException {
    public DuplicateFlightException(long id) {
        super("Flight ID already exists: " + id);
    }
}
