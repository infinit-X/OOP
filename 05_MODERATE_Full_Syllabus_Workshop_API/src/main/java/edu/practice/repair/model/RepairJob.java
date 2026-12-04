package edu.practice.repair.model;

public abstract class RepairJob {
    private final long id;
    private final String ticketCode;
    private final int estimatedMinutes;
    private final int partsCost;

    protected RepairJob(long id, String ticketCode, int estimatedMinutes, int partsCost) {
        this.id = id;
        this.ticketCode = ticketCode;
        this.estimatedMinutes = estimatedMinutes;
        this.partsCost = partsCost;
    }

    public long getId() {
        return id;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public int getPartsCost() {
        return partsCost;
    }

    public abstract int quoteUnits(int minutes);

    public abstract int priority();
}
