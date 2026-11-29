package com.example.travel_planner.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.travel_planner.entity.Travel;
import com.example.travel_planner.repository.TravelRepository;

@Service
public class TravelService {

    private final TravelRepository repository;

    public TravelService(TravelRepository repository) {
        this.repository = repository;
    }

    // GET - View all trips
    public List<Travel> getAllTrips() {
        return repository.findAll();
    }

    // GET - View trip by ID
    public Travel getTripById(int id) {
        return repository.findById(id).orElse(null);
    }

    // POST - Add new trip
    public Travel addTrip(Travel travel) {
        return repository.save(travel);
    }

    // PUT - Update trip
    public Travel updateTrip(int id, Travel travel) {

        Travel existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setDestination(travel.getDestination());
            existing.setStartDate(travel.getStartDate());
            existing.setEndDate(travel.getEndDate());
            existing.setBudget(travel.getBudget());
            existing.setTravelType(travel.getTravelType());

            return repository.save(existing);
        }

        return null;
    }

    // DELETE - Delete trip
    public String deleteTrip(int id) {

        if (repository.existsById(id)) {
            repository.deleteById(id);
            return "Trip deleted successfully";
        }

        return "Trip not found";
    }
}