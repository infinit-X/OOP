package edu.practice.airport.repository;

import edu.practice.airport.model.DomesticFlight;
import edu.practice.airport.model.Flight;
import edu.practice.airport.model.InternationalFlight;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryFlightRepository implements FlightRepository {
    private final Map<Long, Flight> map = new ConcurrentHashMap<>();

    public InMemoryFlightRepository() {
        map.put(401L, new DomesticFlight(401, "UL-401", "T1", 101, 4, true));
        map.put(402L, new DomesticFlight(402, "UL-402", "T2", 50, 2, false));
        // TODO after Task 2: seed InternationalFlight(403, "EK-403", "T1", 150, 6, 4, true).
        map.put(403L, new InternationalFlight(403, "EK-403", "T1", 150, 6, 4, true));
    }

    @Override
    public Collection<Flight> all() {
        return List.copyOf(map.values());
    }

    @Override
    public Flight find(long id) {
        return map.get(id);
    }

    @Override
    public boolean exists(long id) {
        return map.containsKey(id);
    }

    @Override
    public void save(Flight flight) {
        map.put(flight.getId(), flight);
    }

    @Override
    public boolean deleteById(long id) {
        return map.remove(id) != null;
    }
}
