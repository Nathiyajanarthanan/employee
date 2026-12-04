package com.movieticket;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class Show {
    private final long id;
    private final Movie movie;
    private final Theatre theatre;
    private final Screen screen;
    private final LocalDateTime startTime;
    private final Map<String, SeatStatus> seatStatuses = new HashMap<>();

    public Show(long id, Movie movie, Theatre theatre, Screen screen, LocalDateTime startTime) {
        this.id = id;
        this.movie = movie;
        this.theatre = theatre;
        this.screen = screen;
        this.startTime = startTime;
        for (Seat seat : screen.getSeats()) {
            seatStatuses.put(seat.getId(), SeatStatus.AVAILABLE);
        }
    }

    public long getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public Screen getScreen() { return screen; }
    public LocalDateTime getStartTime() { return startTime; }

    public synchronized SeatStatus getSeatStatus(String seatId) {
        SeatStatus status = seatStatuses.get(seatId);
        if (status == null) throw new IllegalArgumentException("Unknown seat: " + seatId);
        return status;
    }

    synchronized boolean changeSeatStatus(String seatId, SeatStatus expected, SeatStatus next) {
        if (seatStatuses.get(seatId) != expected) return false;
        seatStatuses.put(seatId, next);
        return true;
    }
}
