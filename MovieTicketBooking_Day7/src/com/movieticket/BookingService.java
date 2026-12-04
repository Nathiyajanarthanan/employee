package com.movieticket;

import java.time.Duration;
import java.util.*;

public class BookingService {
    private final SeatLockService seatLockService = new SeatLockService(Duration.ofMinutes(5));
    private final Map<String, Booking> bookings = new HashMap<>();

    public Booking createBooking(String customerName, Show show, List<Seat> seats) {
        if (customerName == null || customerName.isBlank() || seats == null || seats.isEmpty()) {
            throw new IllegalArgumentException("Customer and at least one seat are required");
        }
        boolean locked = seatLockService.lockSeats(show, seats, customerName);
        if (!locked) throw new IllegalStateException("One or more seats are not available");

        Booking booking = new Booking(customerName, show, seats);
        bookings.put(booking.getId(), booking);
        return booking;
    }

    public Payment pay(String bookingId, boolean paymentSucceeds) {
        Booking booking = getBooking(bookingId);
        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new IllegalStateException("Booking is not pending");
        }

        Payment payment = new Payment(
                booking.getTotalAmount(),
                paymentSucceeds ? PaymentStatus.SUCCESS : PaymentStatus.FAILED
        );

        if (paymentSucceeds) {
            seatLockService.confirmLocks(booking.getShow(), booking.getSeats(), booking.getCustomerName());
            booking.setStatus(BookingStatus.CONFIRMED);
        } else {
            seatLockService.releaseLocks(booking.getShow(), booking.getSeats(), booking.getCustomerName());
            booking.setStatus(BookingStatus.FAILED);
        }
        return payment;
    }

    public void cancelBooking(String bookingId) {
        Booking booking = getBooking(bookingId);
        if (booking.getStatus() != BookingStatus.CONFIRMED) {
            throw new IllegalStateException("Only confirmed bookings can be cancelled");
        }
        synchronized (booking.getShow()) {
            for (Seat seat : booking.getSeats()) {
                if (!booking.getShow().changeSeatStatus(seat.getId(), SeatStatus.BOOKED, SeatStatus.AVAILABLE)) {
                    throw new IllegalStateException("Could not release seat " + seat.getId());
                }
            }
            booking.setStatus(BookingStatus.CANCELLED);
        }
    }

    public Booking getBooking(String bookingId) {
        Booking booking = bookings.get(bookingId);
        if (booking == null) throw new IllegalArgumentException("Booking not found");
        return booking;
    }
}
