package edu.practice.airport.model;

public class DomesticFlight extends Flight {
    private final boolean connecting;

    public DomesticFlight(long id, String flightCode, String terminal,
                          int passengers, int baggageTons, boolean connecting) {
        super(id, flightCode, terminal, passengers, baggageTons);
        this.connecting = connecting;
    }

    public boolean isConnecting() {
        return connecting;
    }

    @Override
    public int crewUnits(int delayMinutes) {
        // TODO (Task 1.1): reject delayMinutes < 0 with IllegalArgumentException;
        // passengerBlocks = ceiling(passengers / 50); base = 10 + passengerBlocks * 4;
        // if delayMinutes > 30, add 5 per commenced 30-minute block beyond 30;
        // use long intermediate arithmetic and safe int conversion.
        if (delayMinutes < 0) {
            throw new IllegalArgumentException("delayminutes cannot be negative");
        }
        long finalCrewUnits;
        long blocks = (getPassengers() + 49L) / 50L;
        long baseCrew = 10L + blocks * 4L;
        long extraBlocks = ((delayMinutes - 30L) + 29L) / 30L;
        if (delayMinutes > 30) {
            finalCrewUnits = 5L * extraBlocks + baseCrew;
        }
        else {
            finalCrewUnits = baseCrew;
        }
        return Math.toIntExact(finalCrewUnits);
    }

    @Override
    public int fuelUnits() {
        // TODO (Task 1.1): 2 * passengers + 10 * baggageTons using long and safe int conversion.
        long fuelUnits = 2L * getPassengers() + 10L * getBaggageTons();
        return Math.toIntExact(fuelUnits);
    }

    @Override
    public int priority() {
        // TODO (Task 1.2): 3 when connecting is true; otherwise 1.
        if (isConnecting()) {
            return 3;
        }
        else {
            return 1;
        }
    }
}
