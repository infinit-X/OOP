package edu.practice.airport.model;

public class ResourceQuote {
    private long id;
    private String flightCode;
    private int priority;
    private int crewUnits;
    private int fuelUnits;

    public ResourceQuote() {
    }

    public ResourceQuote(long id, String flightCode, int priority, int crewUnits, int fuelUnits) {
        this.id = id;
        this.flightCode = flightCode;
        this.priority = priority;
        this.crewUnits = crewUnits;
        this.fuelUnits = fuelUnits;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public void setFlightCode(String flightCode) {
        this.flightCode = flightCode;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getCrewUnits() {
        return crewUnits;
    }

    public void setCrewUnits(int crewUnits) {
        this.crewUnits = crewUnits;
    }

    public int getFuelUnits() {
        return fuelUnits;
    }

    public void setFuelUnits(int fuelUnits) {
        this.fuelUnits = fuelUnits;
    }
}
