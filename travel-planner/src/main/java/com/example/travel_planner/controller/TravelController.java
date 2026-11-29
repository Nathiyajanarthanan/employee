package com.example.travel_planner.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.travel_planner.entity.Travel;
import com.example.travel_planner.service.TravelService;

@RestController
@RequestMapping("/travel")
public class TravelController {

    private final TravelService service;

    public TravelController(TravelService service) {
        this.service = service;
    }

    // GET - All trips
    @GetMapping
    public List<Travel> getAllTrips() {
        return service.getAllTrips();
    }

    // GET - Trip by ID
    @GetMapping("/{id}")
    public Travel getTripById(@PathVariable int id) {
        return service.getTripById(id);
    }

    // POST - Add trip
    @PostMapping
    public Travel addTrip(@RequestBody Travel travel) {
        return service.addTrip(travel);
    }

    // PUT - Update trip
    @PutMapping("/{id}")
    public Travel updateTrip(
            @PathVariable int id,
            @RequestBody Travel travel) {

        return service.updateTrip(id, travel);
    }

    // DELETE - Delete trip
    @DeleteMapping("/{id}")
    public String deleteTrip(@PathVariable int id) {
        return service.deleteTrip(id);
    }
}