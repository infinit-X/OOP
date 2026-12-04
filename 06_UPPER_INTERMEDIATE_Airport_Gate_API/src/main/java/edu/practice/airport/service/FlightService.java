package edu.practice.airport.service;

import edu.practice.airport.exception.DuplicateFlightException;
import edu.practice.airport.exception.FlightNotFoundException;
import edu.practice.airport.model.AssignedFlight;
import edu.practice.airport.model.Flight;
import edu.practice.airport.model.GatePlan;
import edu.practice.airport.model.InternationalFlight;
import edu.practice.airport.model.NewInternationalFlight;
import edu.practice.airport.model.ResourceQuote;
import edu.practice.airport.model.SkippedFlight;
import edu.practice.airport.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class FlightService {
    private final FlightRepository repository;

    public FlightService(FlightRepository repository) {
        this.repository = repository;
    }

    public Collection<Flight> all() {
        return repository.all();
    }

    public ResourceQuote resources(long id, int delayMinutes) {
        Flight flight = repository.find(id);
        if (flight == null) {
            throw new FlightNotFoundException(id);
        }
        return new ResourceQuote(
                flight.getId(),
                flight.getFlightCode(),
                flight.priority(),
                flight.crewUnits(delayMinutes),
                flight.fuelUnits()
        );
    }

    public Flight addInternational(NewInternationalFlight request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        if (request.getId() < 1 || request.getId() > 10000) {
            throw new IllegalArgumentException("id must be in [1, 10000]");
        }
        if (repository.exists(request.getId())) {
            throw new DuplicateFlightException(request.getId());
        }
        if (request.getFlightCode() == null || request.getFlightCode().trim().isBlank()) {
            throw new IllegalArgumentException("flightCode must be non-null and non-blank");
        }
        String normalizedCode = request.getFlightCode().trim().toUpperCase();
        if (normalizedCode.length() < 3 || normalizedCode.length() > 12) {
            throw new IllegalArgumentException("flightCode length must be in [3, 12]");
        }

        if (request.getTerminal() == null || request.getTerminal().trim().isBlank()) {
            throw new IllegalArgumentException("terminal must be non-null and non-blank");
        }
        String normalizedTerminal = request.getTerminal().trim().toUpperCase();
        if (!normalizedTerminal.equals("T1")
                && !normalizedTerminal.equals("T2")
                && !normalizedTerminal.equals("T3")) {
            throw new IllegalArgumentException("terminal must be T1, T2 or T3");
        }

        if (request.getPassengers() < 1 || request.getPassengers() > 600) {
            throw new IllegalArgumentException("passengers must be in [1, 600]");
        }
        if (request.getBaggageTons() < 0 || request.getBaggageTons() > 50) {
            throw new IllegalArgumentException("baggageTons must be in [0, 50]");
        }
        if (request.getCustomsDesks() < 1 || request.getCustomsDesks() > 20) {
            throw new IllegalArgumentException("customsDesks must be in [1, 20]");
        }

        Flight flight = new InternationalFlight(
                request.getId(),
                normalizedCode,
                normalizedTerminal,
                request.getPassengers(),
                request.getBaggageTons(),
                request.getCustomsDesks(),
                request.isMedicalEmergency()
        );
        // Compute resources before saving to verify overflow safety
        flight.crewUnits(0);
        flight.fuelUnits();
        repository.save(flight);
        return flight;
    }

    public void remove(long id) {
        if (!repository.deleteById(id)) {
            throw new FlightNotFoundException(id);
        }
    }

    public GatePlan plan(int crewBudget, int fuelBudget, boolean urgentOnly, String terminal) {
        if (crewBudget <= 0 || fuelBudget <= 0) {
            throw new IllegalArgumentException("crewBudget and fuelBudget must be positive");
        }

        String normalizedTerminal = (terminal == null) ? "" : terminal.trim().toUpperCase();
        List<Flight> eligible = new ArrayList<>();
        for (Flight f : repository.all()) {
            if (urgentOnly && f.priority() < 3) {
                continue;
            }
            if (!normalizedTerminal.isEmpty() && !f.getTerminal().equalsIgnoreCase(normalizedTerminal)) {
                continue;
            }
            eligible.add(f);
        }

        eligible.sort((first, second) -> {
            int cmp = Integer.compare(second.priority(), first.priority());
            if (cmp != 0) {
                return cmp;
            }
            cmp = Integer.compare(first.crewUnits(0), second.crewUnits(0));
            if (cmp != 0) {
                return cmp;
            }
            cmp = Integer.compare(first.fuelUnits(), second.fuelUnits());
            if (cmp != 0) {
                return cmp;
            }
            return Long.compare(first.getId(), second.getId());
        });

        int crewRemaining = crewBudget;
        int fuelRemaining = fuelBudget;
        List<AssignedFlight> selected = new ArrayList<>();
        List<SkippedFlight> skipped = new ArrayList<>();

        for (Flight f : eligible) {
            int crew = f.crewUnits(0);
            int fuel = f.fuelUnits();
            boolean crewOk = crew <= crewRemaining;
            boolean fuelOk = fuel <= fuelRemaining;

            if (crewOk && fuelOk) {
                selected.add(new AssignedFlight(
                        f.getId(),
                        f.getFlightCode(),
                        f.getTerminal(),
                        f.getClass().getSimpleName(),
                        f.priority(),
                        crew,
                        fuel
                ));
                crewRemaining -= crew;
                fuelRemaining -= fuel;
            } else {
                String reason;
                if (!crewOk && !fuelOk) {
                    reason = "INSUFFICIENT_BOTH";
                } else if (!crewOk) {
                    reason = "INSUFFICIENT_CREW";
                } else {
                    reason = "INSUFFICIENT_FUEL";
                }
                skipped.add(new SkippedFlight(f.getId(), reason));
            }
        }

        int crewUsed = crewBudget - crewRemaining;
        int fuelUsed = fuelBudget - fuelRemaining;
        return new GatePlan(
                crewBudget,
                crewUsed,
                crewRemaining,
                fuelBudget,
                fuelUsed,
                fuelRemaining,
                selected,
                skipped
        );
    }
}
