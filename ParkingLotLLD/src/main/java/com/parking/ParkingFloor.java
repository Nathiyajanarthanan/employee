package com.parking;

import com.parking.vehicle.Vehicle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private final List<ParkingSpot> spots = new ArrayList<>();

    public ParkingFloor(int floorNumber) {
        this.floorNumber = floorNumber;
    }

    public void addSpot(ParkingSpot spot) {
        spots.add(spot);
    }

    // Select the smallest compatible spot first, preserving larger spots where possible.
    public ParkingSpot findAvailableSpot(Vehicle vehicle) {
        return spots.stream()
                .filter(ParkingSpot::isAvailable)
                .filter(spot -> spot.canFit(vehicle))
                .min(Comparator.comparingInt(spot -> spot.getSpotType().ordinal()))
                .orElse(null);
    }

    public int getFloorNumber() { return floorNumber; }
    public List<ParkingSpot> getSpots() { return List.copyOf(spots); }
}
