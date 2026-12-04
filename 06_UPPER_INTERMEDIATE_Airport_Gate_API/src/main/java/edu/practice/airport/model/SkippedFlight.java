package edu.practice.airport.model;

public class SkippedFlight {
    private long id;
    private String reason;

    public SkippedFlight() {
    }

    public SkippedFlight(long id, String reason) {
        this.id = id;
        this.reason = reason;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
