package edu.practice.repair.model;

public class StandardRepair extends RepairJob {
    private final boolean warranty;

    public StandardRepair(long id, String ticketCode, int estimatedMinutes, int partsCost, boolean warranty) {
        super(id, ticketCode, estimatedMinutes, partsCost);
        this.warranty = warranty;
    }

    public boolean isWarranty() {
        return warranty;
    }

    @Override
    public int quoteUnits(int minutes) {
        // TODO (Task 1.1): reject minutes <= 0 with IllegalArgumentException;
        // billableHours = ceiling(minutes / 60); quoteUnits = billableHours * 20 + partsCost
        // using long intermediate arithmetic and safe int conversion.
        if (minutes <= 0) {
            throw new IllegalArgumentException("Time cannot be 0 or negative");
        }
        long billableHours = ((long) minutes + 59L) / 60L;
        long quoteUnits = billableHours * 20L + getPartsCost();

        return Math.toIntExact(quoteUnits);
    }

    @Override
    public int priority() {
        // TODO (Task 1.2): 3 when warranty is true; otherwise 1.
        if  (isWarranty()) {
            return 3;
        }
        return 1;
    }
}
