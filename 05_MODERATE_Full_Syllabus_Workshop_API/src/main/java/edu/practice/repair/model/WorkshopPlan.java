package edu.practice.repair.model;

import java.util.List;

public class WorkshopPlan {
    private int budget;
    private int budgetUsed;
    private int budgetRemaining;
    private List<PlanLine> selected;
    private List<Long> skipped;

    public WorkshopPlan() {
    }

    public WorkshopPlan(int budget, int budgetUsed, int budgetRemaining,
                        List<PlanLine> selected, List<Long> skipped) {
        this.budget = budget;
        this.budgetUsed = budgetUsed;
        this.budgetRemaining = budgetRemaining;
        this.selected = selected;
        this.skipped = skipped;
    }

    public int getBudget() {
        return budget;
    }

    public void setBudget(int budget) {
        this.budget = budget;
    }

    public int getBudgetUsed() {
        return budgetUsed;
    }

    public void setBudgetUsed(int budgetUsed) {
        this.budgetUsed = budgetUsed;
    }

    public int getBudgetRemaining() {
        return budgetRemaining;
    }

    public void setBudgetRemaining(int budgetRemaining) {
        this.budgetRemaining = budgetRemaining;
    }

    public List<PlanLine> getSelected() {
        return selected;
    }

    public void setSelected(List<PlanLine> selected) {
        this.selected = selected;
    }

    public List<Long> getSkipped() {
        return skipped;
    }

    public void setSkipped(List<Long> skipped) {
        this.skipped = skipped;
    }
}
