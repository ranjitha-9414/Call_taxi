package com.ranjitha.calltaxi.dto;

public class TaxiSummary {

    private int taxiId;
    private int totalEarnings;
    private int totalBookings;
    private char currentLocation;
    private int freeTime;

    public TaxiSummary(int taxiId, int totalEarnings,
                       int totalBookings, char currentLocation,
                       int freeTime) {
        this.taxiId = taxiId;
        this.totalEarnings = totalEarnings;
        this.totalBookings = totalBookings;
        this.currentLocation = currentLocation;
        this.freeTime = freeTime;
    }

    public int getTaxiId() { return taxiId; }
    public int getTotalEarnings() { return totalEarnings; }
    public int getTotalBookings() { return totalBookings; }
    public char getCurrentLocation() { return currentLocation; }
    public int getFreeTime() { return freeTime; }
}
