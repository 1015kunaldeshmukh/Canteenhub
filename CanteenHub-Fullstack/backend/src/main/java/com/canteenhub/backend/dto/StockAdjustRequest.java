package com.canteenhub.backend.dto;

public class StockAdjustRequest {
    /** Positive to restock, negative to consume/deduct stock. */
    private Double delta;
    private String note;

    public Double getDelta() { return delta; }
    public void setDelta(Double delta) { this.delta = delta; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
