package edu.practice.airport.controller;

import edu.practice.airport.model.Flight;
import edu.practice.airport.model.GatePlan;
import edu.practice.airport.model.NewInternationalFlight;
import edu.practice.airport.model.ResourceQuote;
import edu.practice.airport.service.FlightService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;

@RestController
@RequestMapping("/flights")
public class FlightController {
    private final FlightService service;

    public FlightController(FlightService service) {
        this.service = service;
    }

    @GetMapping
    public Collection<Flight> all() {
        return service.all();
    }

    @GetMapping("/{id}/resources")
    public ResourceQuote resources(
            @PathVariable("id") long id,
            @RequestParam(name = "delayMinutes", defaultValue = "0") int delayMinutes) {
        return service.resources(id, delayMinutes);
    }

    @PostMapping("/international")
    public ResponseEntity<Flight> addInternational(@RequestBody NewInternationalFlight request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addInternational(request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") long id) {
        service.remove(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/plan")
    public GatePlan plan(
            @RequestParam("crewBudget") int crewBudget,
            @RequestParam("fuelBudget") int fuelBudget,
            @RequestParam(name = "urgentOnly", defaultValue = "false") boolean urgentOnly,
            @RequestParam(name = "terminal", defaultValue = "") String terminal) {
        return service.plan(crewBudget, fuelBudget, urgentOnly, terminal);
    }
}
