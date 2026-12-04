package edu.practice.repair.exception;

public class RepairNotFoundException extends RuntimeException {
    public RepairNotFoundException(long id) {
        super("Repair job not found: " + id);
    }
}
