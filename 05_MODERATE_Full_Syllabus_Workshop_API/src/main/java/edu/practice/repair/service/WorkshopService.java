package edu.practice.repair.service;

import edu.practice.repair.exception.RepairNotFoundException;
import edu.practice.repair.model.*;
import edu.practice.repair.repository.RepairRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class WorkshopService {
    private final RepairRepository repository;

    public WorkshopService(RepairRepository repository) {
        this.repository = repository;
    }

    public Collection<RepairJob> all() {
        return repository.all();
    }

    public int quote(long id, int minutes) {
        // TODO (Task 3.1): look up repair job by ID (throw RepairNotFoundException if missing)
        // and return job.quoteUnits(minutes) polymorphically.
        if (repository.find(id) == null) {
            throw new RepairNotFoundException(id);
        }
        return repository.find(id).quoteUnits(minutes);
    }

    public RepairJob addExpress(NewExpressRepair request) {
        // TODO (Task 3.2): validate request fields (including non-blank ticketCode with trim/length/uppercase),
        // reject duplicate IDs, compute quoteUnits(estimatedMinutes) before saving, and return created ExpressRepair.
        if (request == null || request.getTicketCode().trim().isBlank()) {
            throw new IllegalArgumentException("Request/TicketCode: must be non-null and non-blank");
        }
        if (repository.exists(request.getId())) {
            throw new IllegalArgumentException("Cannot be dupliccated");
        }
        if (request.getId() < 0 || request.getId() > 10000) {
            throw new IllegalArgumentException("ID must be [1:10000]");
        }
        if (request.getEstimatedMinutes() < 1 || request.getEstimatedMinutes() > 10000) {
            throw new IllegalArgumentException("ID must be [1:10000]");
        }
        if (request.getPartsCost() < 0 || request.getPartsCost() > 10000) {
            throw new IllegalArgumentException("ID must be [1:10000]");
        }
        if (request.getSurcharge() < 0 || request.getSurcharge() > 10000) {
            throw new IllegalArgumentException("ID must be [1:10000]");
        }

        RepairJob job = new ExpressRepair(request.getId(), request.getTicketCode(), request.getEstimatedMinutes(), request.getPartsCost(), request.getSurcharge(), request.isCritical());
        int quoteUnits = job.quoteUnits(request.getEstimatedMinutes());
        repository.save(job);
        return job;
    }

    public WorkshopPlan plan(int budget, boolean urgentOnly, String codePrefix) {
        // TODO (Task 2.3 & 3.3): validate budget > 0, filter by urgentOnly (priority >= 3) and optional
        // trimmed case-insensitive codePrefix, sort by priority DESC, quoteUnits ASC, id ASC,
        // and greedily select jobs polymorphically without instanceof or casting.
        if (budget <= 0) {
            throw new IllegalArgumentException("Budget can not be negative or zero");
        }
        List<RepairJob> jobsList = new ArrayList<>(repository.all());
        List<RepairJob> eligibleJobs = new ArrayList<>();
        List<PlanLine> selected = new ArrayList<>();
        List<Long> skipped = new ArrayList<>();
        int budgetRemaining = budget;

        for (RepairJob j : jobsList) {
            int jobcost = j.quoteUnits(j.getEstimatedMinutes());
            if (!urgentOnly || j.priority() >= 3) {
                eligibleJobs.add(j);
            }
        }
        String normalisedPrefix = (codePrefix == null) ? "" : codePrefix.trim().toUpperCase();
        List<RepairJob> finalEligible = new ArrayList<>();
        for (RepairJob j : eligibleJobs) {
            if (normalisedPrefix.isEmpty() || j.getTicketCode().toUpperCase().startsWith(normalisedPrefix)) {
                finalEligible.add(j);
            }
        }

        finalEligible.sort((first, second) -> {
            int result = Integer.compare(second.priority(), first.priority());
            if (result != 0) {
                return result;
            }
            result = Integer.compare(first.quoteUnits(first.getEstimatedMinutes()), second.quoteUnits(second.getEstimatedMinutes()));
            if (result != 0) {
                return result;
            }
            return Long.compare(first.getId(), second.getId());
        });

        for (RepairJob j : finalEligible) {
            if (j.quoteUnits(j.getEstimatedMinutes()) <= budgetRemaining) {
                long id = j.getId();
                String ticketCode = j.getTicketCode();
                String type = j.getClass().getSimpleName();
                int priority = j.priority();
                int quoteUnits = j.quoteUnits(j.getEstimatedMinutes());
                PlanLine object = new PlanLine(id, ticketCode, type, priority, quoteUnits);
                selected.add(object);
                budgetRemaining = budgetRemaining - j.quoteUnits(j.getEstimatedMinutes());
            }
            else {
                skipped.add(j.getId());
            }
        }
        long budgetUsed = (long) budget - budgetRemaining;
        return new WorkshopPlan(budget, Math.toIntExact(budgetUsed), budgetRemaining, selected, skipped);
    }
}
