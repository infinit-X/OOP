package edu.practice.airport.model;

public class InternationalFlight extends Flight {
    private final int customsDesks;
    private final boolean medicalEmergency;

    public InternationalFlight(long id,
                               String flightCode,
                               String terminal,
                               int passengers,
                               int baggageTons,
                               int customsDesks,
                               boolean medicalEmergency) {
        super(id, flightCode, terminal, passengers, baggageTons);
        this.customsDesks = customsDesks;
        this.medicalEmergency = medicalEmergency;
    }

    public int getCustomsDesks() {
        return customsDesks;
    }

    public boolean isMedicalEmergency() {
        return medicalEmergency;
    }

    @Override
    public int crewUnits(int delayMinutes) {
        if (delayMinutes < 0) {
            throw new IllegalArgumentException("delayMinutes cannot be negative");
        }
        long finalCrewUnits;
        long baseCrew = 20L + ((getPassengers() + 49L) / 50L) * 5L + 3L * getCustomsDesks();
        long extraBlocks = ((delayMinutes - 30L) + 29L) / 30L;
        if (delayMinutes > 30) {
            finalCrewUnits = 8L * extraBlocks + baseCrew;
        }
        else {
            finalCrewUnits = baseCrew;
        }
        return Math.toIntExact(finalCrewUnits);
    }

    @Override
    public int fuelUnits() {
        long fuelUnits = 3L * getPassengers() + 15L * getBaggageTons();
        return Math.toIntExact(fuelUnits);
    }

    @Override
    public int priority() {
        if (isMedicalEmergency()) {
            return 5;
        }
        else {
            return 2;
        }
    }
}
