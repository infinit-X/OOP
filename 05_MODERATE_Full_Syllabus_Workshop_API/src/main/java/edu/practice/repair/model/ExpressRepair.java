package edu.practice.repair.model;

public class ExpressRepair extends RepairJob{
    private final int surcharge;
    private final boolean critical;

    public ExpressRepair(long id,
                         String ticketCode,
                         int estimatedMinutes,
                         int partsCost,
                         int surcharge,
                         boolean critical) {
        super(id, ticketCode, estimatedMinutes, partsCost);
        this.surcharge = surcharge;
        this.critical = critical;
    }

    public int getSurcharge() {
        return surcharge;
    }

    public boolean isCritical() {
        return critical;
    }

    @Override
    public int quoteUnits(int minutes) {
        long finalQuote;
        if (minutes <= 0) {
            throw new IllegalArgumentException("Time can not be negative or zero");
        }
        long extraHours = ((minutes - 120L) + 59L) / 60L;
        if (minutes <= 120) {
            finalQuote = 50L + getPartsCost() + surcharge;
        }
        else {
            finalQuote = 50L + getPartsCost() + surcharge + 30L * extraHours;
        }
        return Math.toIntExact(finalQuote);
    }

    @Override
    public int priority() {
        if (isCritical()) {
            return 5;
        }
        return 2;
    }
}
