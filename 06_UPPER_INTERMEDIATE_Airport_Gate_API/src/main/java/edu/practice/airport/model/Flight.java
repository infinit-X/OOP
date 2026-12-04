package edu.practice.airport.model;

public abstract class Flight implements Prioritizable {
    private final long id;
    private final String flightCode;
    private final String terminal;
    private final int passengers;
    private final int baggageTons;

    protected Flight(long id, String flightCode, String terminal, int passengers, int baggageTons) {
        this.id = id;
        this.flightCode = flightCode;
        this.terminal = terminal;
        this.passengers = passengers;
        this.baggageTons = baggageTons;
    }

    public long getId() {
        return id;
    }

    public String getFlightCode() {
        return flightCode;
    }

    public String getTerminal() {
        return terminal;
    }

    public int getPassengers() {
        return passengers;
    }

    public int getBaggageTons() {
        return baggageTons;
    }

    public abstract int crewUnits(int delayMinutes);

    public abstract int fuelUnits();
}
