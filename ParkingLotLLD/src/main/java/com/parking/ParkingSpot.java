package com.parking;

import com.parking.enums.SpotType;
import com.parking.enums.VehicleType;
import com.parking.vehicle.Vehicle;

public class ParkingSpot {
    private final int spotNumber;
    private final SpotType spotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(int spotNumber, SpotType spotType) {
        this.spotNumber = spotNumber;
        this.spotType = spotType;
    }

    public boolean isAvailable() {
        return parkedVehicle == null;
    }

    public boolean canFit(Vehicle vehicle) {
        VehicleType type = vehicle.getVehicleType();
        return switch (type) {
            case BIKE -> true;
            case CAR -> spotType == SpotType.COMPACT || spotType == SpotType.LARGE;
            case TRUCK -> spotType == SpotType.LARGE;
        };
    }

    public void park(Vehicle vehicle) {
        if (!isAvailable()) {
            throw new IllegalStateException("Spot " + spotNumber + " is already occupied");
        }
        if (!canFit(vehicle)) {
            throw new IllegalArgumentException("Vehicle cannot fit in spot " + spotNumber);
        }
        parkedVehicle = vehicle;
    }

    public void removeVehicle() {
        if (isAvailable()) {
            throw new IllegalStateException("Spot " + spotNumber + " is already empty");
        }
        parkedVehicle = null;
    }

    public int getSpotNumber() { return spotNumber; }
    public SpotType getSpotType() { return spotType; }
    public Vehicle getParkedVehicle() { return parkedVehicle; }
}
