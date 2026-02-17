package com.ranjitha.calltaxi.dto;

public class BookingRequest {

    private int customerId;
    private char from;
    private char to;
    private int pickupTime;

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public char getFrom() { return from; }
    public void setFrom(char from) { this.from = from; }

    public char getTo() { return to; }
    public void setTo(char to) { this.to = to; }

    public int getPickupTime() { return pickupTime; }
    public void setPickupTime(int pickupTime) { this.pickupTime = pickupTime; }
}
