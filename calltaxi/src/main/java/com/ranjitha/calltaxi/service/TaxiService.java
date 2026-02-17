package com.ranjitha.calltaxi.service;

import com.ranjitha.calltaxi.dto.TaxiSummary;
import com.ranjitha.calltaxi.model.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaxiService {

    private List<Taxi> taxis = new ArrayList<>();
    private int bookingCounter = 1;

    // Constructor: create 4 taxis initially
    public TaxiService() {
        for (int i = 1; i <= 4; i++) {
          
            taxis.add(new Taxi(i));
        }
    }
        public List<TaxiSummary> getTaxiSummaries() {

            List<TaxiSummary> summaries = new ArrayList<>();

            for (Taxi taxi : taxis) {

                TaxiSummary summary = new TaxiSummary(
                    taxi.getTaxiId(),
                    taxi.getTotalEarnings(),
                    taxi.getBookings().size(),
                    taxi.getCurrentLocation(),
                    taxi.getFreeTime()
                );

        summaries.add(summary);
    }

    return summaries;
}

    

    public Taxi bookTaxi(int customerId, char from, char to, int pickupTime) {

        Taxi allocated = null;
        int minDistance = Integer.MAX_VALUE;

        // Step 1 & 2: Check free taxis and find nearest
        for (Taxi taxi : taxis) {

            if (taxi.getFreeTime() <= pickupTime) {

                int distance = Math.abs(taxi.getCurrentLocation() - from);

                if (distance < minDistance) {
                    minDistance = distance;
                    allocated = taxi;
                } else if (distance == minDistance && allocated != null
                        && taxi.getTotalEarnings() < allocated.getTotalEarnings()) {
                    allocated = taxi;
                }
            }
        }

        if (allocated == null) {
            return null; // No taxi available
        }

        // Step 3: Calculate trip
        int steps = Math.abs(to - from);
        int distanceKm = steps * 15;
        int dropTime = pickupTime + steps;

        int amount = calculateAmount(distanceKm);

        Booking booking = new Booking(
                bookingCounter++,
                customerId,
                from,
                to,
                pickupTime,
                dropTime,
                amount
        );

        // Step 4: Update taxi details
        allocated.getBookings().add(booking);
        allocated.addEarnings(amount);
        allocated.setCurrentLocation(to);
        allocated.setFreeTime(dropTime);

        return allocated;
    }

    private int calculateAmount(int distance) {
        if (distance <= 5)
            return 100;
        return 100 + (distance - 5) * 10;
    }

    public List<Taxi> getAllTaxis() {
        return taxis;
    }
}
