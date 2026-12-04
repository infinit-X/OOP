package edu.practice.repair.model;

public class NewExpressRepair {
    private long id;
    private String ticketCode;
    private int estimatedMinutes;
    private int partsCost;
    private int surcharge;
    private boolean critical;

    public NewExpressRepair() {
    }

    public NewExpressRepair(long id, String ticketCode, int estimatedMinutes,
                            int partsCost, int surcharge, boolean critical) {
        this.id = id;
        this.ticketCode = ticketCode;
        this.estimatedMinutes = estimatedMinutes;
        this.partsCost = partsCost;
        this.surcharge = surcharge;
        this.critical = critical;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTicketCode() {
        return ticketCode;
    }

    public void setTicketCode(String ticketCode) {
        this.ticketCode = ticketCode;
    }

    public int getEstimatedMinutes() {
        return estimatedMinutes;
    }

    public void setEstimatedMinutes(int estimatedMinutes) {
        this.estimatedMinutes = estimatedMinutes;
    }

    public int getPartsCost() {
        return partsCost;
    }

    public void setPartsCost(int partsCost) {
        this.partsCost = partsCost;
    }

    public int getSurcharge() {
        return surcharge;
    }

    public void setSurcharge(int surcharge) {
        this.surcharge = surcharge;
    }

    public boolean isCritical() {
        return critical;
    }

    public void setCritical(boolean critical) {
        this.critical = critical;
    }
}
