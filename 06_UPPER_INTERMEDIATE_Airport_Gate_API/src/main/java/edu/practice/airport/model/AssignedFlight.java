package edu.practice.airport.model;

public class AssignedFlight {
    private long id;
    private String flightCode;
    private String terminal;
    private String type;
    private int priority;
    private int crewUnits;
    private int fuelUnits;

    public AssignedFlight() {
    }

    public AssignedFlight(long id, String flightCode, String terminal, String type,
                          int priority, int crewUnits, int fuelUnits) {
        this.id = id;
        this.flightCode = flightCode;
        this.terminal = terminal;
        this.type = type;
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

    public String getTerminal() {
        return terminal;
    }

    public void setTerminal(String terminal) {
        this.terminal = terminal;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
