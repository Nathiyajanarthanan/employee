package com.movieticket;

import java.util.List;
import java.util.UUID;

public class Booking {
    private final String id = UUID.randomUUID().toString();
    private final String customerName;
    private final Show show;
    private final List<Seat> seats;
    private final double totalAmount;
    private BookingStatus status = BookingStatus.PENDING;

    public Booking(String customerName, Show show, List<Seat> seats) {
        this.customerName = customerName;
        this.show = show;
        this.seats = List.copyOf(seats);
        this.totalAmount = seats.stream().mapToDouble(Seat::getPrice).sum();
    }

    public String getId() { return id; }
    public String getCustomerName() { return customerName; }
    public Show getShow() { return show; }
    public List<Seat> getSeats() { return seats; }
    public double getTotalAmount() { return totalAmount; }
    public BookingStatus getStatus() { return status; }
    void setStatus(BookingStatus status) { this.status = status; }
}
