package edu.practice.repair.controller;

import edu.practice.repair.model.ExpressRepair;
import edu.practice.repair.model.NewExpressRepair;
import edu.practice.repair.model.RepairJob;
import edu.practice.repair.model.WorkshopPlan;
import edu.practice.repair.service.WorkshopService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/repairs")
public class WorkshopController {
    private final WorkshopService service;

    public WorkshopController(WorkshopService service) {
        this.service = service;
    }

    @GetMapping
    public Collection<RepairJob> all() {
        return service.all();
    }

    @GetMapping("/{id}/quote")
    public Map<String, Integer> quote(
            @PathVariable("id") long id,
            @RequestParam("minutes") int minutes) {
        // TODO (Task 4.1): return {"quoteUnits": ...}
        return Map.of("quoteUnits", service.quote(id, minutes));
    }

    @PostMapping("/express")
    public ResponseEntity<RepairJob> addExpress(@RequestBody NewExpressRepair request) {
        // TODO (Task 4.2): create express repair and return HTTP 201 Created with body.

        return ResponseEntity.status(HttpStatus.CREATED).body(service.addExpress(request));
    }

    @GetMapping("/plan")
    public WorkshopPlan plan(
            @RequestParam("budget") int budget,
            @RequestParam(name = "urgentOnly", defaultValue = "false") boolean urgentOnly,
            @RequestParam(name = "codePrefix", defaultValue = "") String codePrefix) {
        // TODO (Task 4.3): delegate to WorkshopService.plan(budget, urgentOnly, codePrefix).
        return service.plan(budget, urgentOnly, codePrefix);
    }
}
