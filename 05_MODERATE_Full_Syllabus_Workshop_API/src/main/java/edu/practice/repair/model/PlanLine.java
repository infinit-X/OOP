package edu.practice.repair.model;

public class PlanLine {
    private long id;
    private String ticketCode;
    private String type;
    private int priority;
    private int quoteUnits;

    public PlanLine() {
    }

    public PlanLine(long id,
                    String ticketCode,
                    String type,
                    int priority,
                    int quoteUnits) {
        this.id = id;
        this.ticketCode = ticketCode;
        this.type = type;
        this.priority = priority;
        this.quoteUnits = quoteUnits;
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getQuoteUnits() {
        return quoteUnits;
    }

    public void setQuoteUnits(int quoteUnits) {
        this.quoteUnits = quoteUnits;
    }
}
