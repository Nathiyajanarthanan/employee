package com.parking;

import com.parking.enums.SpotType;
import com.parking.vehicle.Bike;
import com.parking.vehicle.Car;
import com.parking.vehicle.Truck;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot();

        ParkingFloor groundFloor = new ParkingFloor(0);
        groundFloor.addSpot(new ParkingSpot(101, SpotType.BIKE));
        groundFloor.addSpot(new ParkingSpot(102, SpotType.COMPACT));
        groundFloor.addSpot(new ParkingSpot(103, SpotType.LARGE));
        parkingLot.addFloor(groundFloor);

        var carTicket = parkingLot.parkVehicle(new Car("TN-01-AB-1234"));
        var bikeTicket = parkingLot.parkVehicle(new Bike("TN-02-CD-5678"));
        var truckTicket = parkingLot.parkVehicle(new Truck("TN-03-EF-9012"));

        System.out.println("Car ticket: " + (carTicket != null ? carTicket.getTicketId() : "No spot"));
        System.out.println("Bike ticket: " + (bikeTicket != null ? bikeTicket.getTicketId() : "No spot"));
        System.out.println("Truck ticket: " + (truckTicket != null ? truckTicket.getTicketId() : "No spot"));
        System.out.println("Available spots: " + parkingLot.getAvailableSpotCount());

        if (carTicket != null) {
            long fee = parkingLot.unparkVehicle(carTicket.getTicketId());
            System.out.println("Car parking fee: Rs. " + fee);
        }
        System.out.println("Available spots after car exits: " + parkingLot.getAvailableSpotCount());
    }
}
