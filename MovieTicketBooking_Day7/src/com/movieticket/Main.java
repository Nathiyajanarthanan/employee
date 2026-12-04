package com.movieticket;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Movie movie = new Movie(1, "The Last Journey", 140, "Tamil");

        List<Seat> seats = List.of(
                new Seat("A1", SeatType.REGULAR, 150),
                new Seat("A2", SeatType.REGULAR, 150),
                new Seat("B1", SeatType.PREMIUM, 250),
                new Seat("C1", SeatType.RECLINER, 400)
        );

        Screen screen = new Screen(1, "Screen 1", seats);
        Theatre theatre = new Theatre(1, "City Cinemas", "Coimbatore", List.of(screen));
        Show show = new Show(101, movie, theatre, screen, LocalDateTime.now().plusHours(2));

        BookingService bookingService = new BookingService();

        Booking booking = bookingService.createBooking("Nathiya", show, List.of(seats.get(0), seats.get(1)));
        System.out.println("Booking ID: " + booking.getId());
        System.out.println("Movie: " + show.getMovie().getTitle());
        System.out.println("Theatre: " + show.getTheatre().getName());
        System.out.println("Seats: A1, A2");
        System.out.println("Total: Rs. " + booking.getTotalAmount());
        System.out.println("Payment: " + bookingService.pay(booking.getId(), true).getStatus());
        System.out.println("Booking status: " + booking.getStatus());
        System.out.println("Seat A1 status: " + show.getSeatStatus("A1"));
    }
}
