package edu.practice.airport.repository;

import edu.practice.airport.model.Flight;

import java.util.Collection;

public interface FlightRepository {
    Collection<Flight> all();

    Flight find(long id);

    boolean exists(long id);

    void save(Flight flight);

    boolean deleteById(long id);
}
