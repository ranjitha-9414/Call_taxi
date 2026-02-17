package com.ranjitha.calltaxi.model;

import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentLocation = 'A';
    private int freeTime = 0;
    private int totalEarnings = 0;
    private List<Booking> bookings = new ArrayList<>();

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
    }

    // getters & setters
    public int getTaxiId() { return taxiId; }

    public char getCurrentLocation() { return currentLocation; }
    public void setCurrentLocation(char currentLocation) {
        this.currentLocation = currentLocation;
    }

    public int getFreeTime() { return freeTime; }
    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }

    public int getTotalEarnings() { return totalEarnings; }
    public void addEarnings(int amount) {
        this.totalEarnings += amount;
    }

    public List<Booking> getBookings() { return bookings; }
}
