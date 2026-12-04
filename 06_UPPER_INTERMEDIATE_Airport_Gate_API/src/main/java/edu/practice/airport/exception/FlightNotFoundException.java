package edu.practice.airport.exception;

public class FlightNotFoundException extends RuntimeException {
    public FlightNotFoundException(long id) {
        super("Flight not found: " + id);
    }
}
