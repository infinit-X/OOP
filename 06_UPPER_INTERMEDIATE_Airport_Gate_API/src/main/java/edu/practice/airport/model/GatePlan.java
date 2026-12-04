package edu.practice.airport.model;

import java.util.List;

public class GatePlan {
    private int crewBudget;
    private int crewUsed;
    private int crewRemaining;
    private int fuelBudget;
    private int fuelUsed;
    private int fuelRemaining;
    private List<AssignedFlight> selected;
    private List<SkippedFlight> skipped;

    public GatePlan() {
    }

    public GatePlan(int crewBudget, int crewUsed, int crewRemaining,
                    int fuelBudget, int fuelUsed, int fuelRemaining,
                    List<AssignedFlight> selected, List<SkippedFlight> skipped) {
        this.crewBudget = crewBudget;
        this.crewUsed = crewUsed;
        this.crewRemaining = crewRemaining;
        this.fuelBudget = fuelBudget;
        this.fuelUsed = fuelUsed;
        this.fuelRemaining = fuelRemaining;
        this.selected = selected;
        this.skipped = skipped;
    }

    public int getCrewBudget() {
        return crewBudget;
    }

    public void setCrewBudget(int crewBudget) {
        this.crewBudget = crewBudget;
    }

    public int getCrewUsed() {
        return crewUsed;
    }

    public void setCrewUsed(int crewUsed) {
        this.crewUsed = crewUsed;
    }

    public int getCrewRemaining() {
        return crewRemaining;
    }

    public void setCrewRemaining(int crewRemaining) {
        this.crewRemaining = crewRemaining;
    }

    public int getFuelBudget() {
        return fuelBudget;
    }

    public void setFuelBudget(int fuelBudget) {
        this.fuelBudget = fuelBudget;
    }

    public int getFuelUsed() {
        return fuelUsed;
    }

    public void setFuelUsed(int fuelUsed) {
        this.fuelUsed = fuelUsed;
    }

    public int getFuelRemaining() {
        return fuelRemaining;
    }

    public void setFuelRemaining(int fuelRemaining) {
        this.fuelRemaining = fuelRemaining;
    }

    public List<AssignedFlight> getSelected() {
        return selected;
    }

    public void setSelected(List<AssignedFlight> selected) {
        this.selected = selected;
    }

    public List<SkippedFlight> getSkipped() {
        return skipped;
    }

    public void setSkipped(List<SkippedFlight> skipped) {
        this.skipped = skipped;
    }
}
