package com.parking;

import com.parking.vehicle.Vehicle;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private final List<ParkingFloor> floors = new ArrayList<>();
    private final Map<String, ParkingTicket> activeTickets = new HashMap<>();
    private final Map<String, String> activeTicketByLicensePlate = new HashMap<>();

    public void addFloor(ParkingFloor floor) {
        floors.add(floor);
    }

    public synchronized ParkingTicket parkVehicle(Vehicle vehicle) {
        if (activeTicketByLicensePlate.containsKey(vehicle.getLicensePlate())) {
            throw new IllegalStateException("This vehicle is already parked");
        }

        for (ParkingFloor floor : floors) {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);
            if (spot != null) {
                spot.park(vehicle);
                ParkingTicket ticket = new ParkingTicket(vehicle, spot);
                activeTickets.put(ticket.getTicketId(), ticket);
                activeTicketByLicensePlate.put(vehicle.getLicensePlate(), ticket.getTicketId());
                return ticket;
            }
        }
        return null; // No compatible spot is currently available.
    }

    public synchronized long unparkVehicle(String ticketId) {
        ParkingTicket ticket = activeTickets.get(ticketId);
        if (ticket == null) {
            throw new IllegalArgumentException("Invalid or already-used ticket ID");
        }

        long fee = ticket.calculateFee(LocalDateTime.now());
        ticket.getParkingSpot().removeVehicle();
        activeTickets.remove(ticketId);
        activeTicketByLicensePlate.remove(ticket.getVehicle().getLicensePlate());
        return fee;
    }

    public synchronized int getAvailableSpotCount() {
        return (int) floors.stream()
                .flatMap(floor -> floor.getSpots().stream())
                .filter(ParkingSpot::isAvailable)
                .count();
    }
}
