package edu.practice.airport.model;

public class NewInternationalFlight {
    private long id;
    private String flightCode;
    private String terminal;
    private int passengers;
    private int baggageTons;
    private int customsDesks;
    private boolean medicalEmergency;

    public NewInternationalFlight() {
    }

    public NewInternationalFlight(long id, String flightCode, String terminal,
                                  int passengers, int baggageTons,
                                  int customsDesks, boolean medicalEmergency) {
        this.id = id;
        this.flightCode = flightCode;
        this.terminal = terminal;
        this.passengers = passengers;
        this.baggageTons = baggageTons;
        this.customsDesks = customsDesks;
        this.medicalEmergency = medicalEmergency;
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

    public int getPassengers() {
        return passengers;
    }

    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }

    public int getBaggageTons() {
        return baggageTons;
    }

    public void setBaggageTons(int baggageTons) {
        this.baggageTons = baggageTons;
    }

    public int getCustomsDesks() {
        return customsDesks;
    }

    public void setCustomsDesks(int customsDesks) {
        this.customsDesks = customsDesks;
    }

    public boolean isMedicalEmergency() {
        return medicalEmergency;
    }

    public void setMedicalEmergency(boolean medicalEmergency) {
        this.medicalEmergency = medicalEmergency;
    }
}
