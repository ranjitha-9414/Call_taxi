package com.ranjitha.calltaxi.controller;

import com.ranjitha.calltaxi.dto.BookingRequest;
import com.ranjitha.calltaxi.dto.TaxiSummary;
import com.ranjitha.calltaxi.model.Taxi;
import com.ranjitha.calltaxi.service.TaxiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/taxi")
public class TaxiController {

    private final TaxiService taxiService;

    public TaxiController(TaxiService taxiService) {
        this.taxiService = taxiService;
    }

    // Book taxi endpoint
    @PostMapping("/book")
public Object bookTaxi(@RequestBody BookingRequest request) {

    Taxi taxi = taxiService.bookTaxi(
            request.getCustomerId(),
            request.getFrom(),
            request.getTo(),
            request.getPickupTime()
    );

    if (taxi == null) {
        return "Booking Rejected. No Taxi Available.";
    }

    return taxi;
}


    // View all taxis
    @GetMapping("/all")
    public List<TaxiSummary> getAllTaxis() {
        return taxiService.getTaxiSummaries();
    }

    @GetMapping("/{id}")
    public Taxi getTaxiById(@PathVariable int id) {

        for (Taxi taxi : taxiService.getAllTaxis()) {
            if (taxi.getTaxiId() == id) {
                return taxi;
            }
        }

        return null;
    }

}
