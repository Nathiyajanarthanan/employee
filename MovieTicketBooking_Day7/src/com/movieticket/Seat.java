package com.movieticket;

public class Seat {
    private final String id;
    private final SeatType type;
    private final double price;

    public Seat(String id, SeatType type, double price) {
        this.id = id;
        this.type = type;
        this.price = price;
    }

    public String getId() { return id; }
    public SeatType getType() { return type; }
    public double getPrice() { return price; }
}
