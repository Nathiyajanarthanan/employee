package com.movieticket;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class SeatLockService {
    private static class LockInfo {
        final String owner;
        final Instant expiresAt;
        LockInfo(String owner, Instant expiresAt) {
            this.owner = owner;
            this.expiresAt = expiresAt;
        }
    }

    private final Map<Long, Map<String, LockInfo>> locksByShow = new HashMap<>();
    private final Duration lockDuration;

    public SeatLockService(Duration lockDuration) {
        this.lockDuration = lockDuration;
    }

    public synchronized boolean lockSeats(Show show, List<Seat> seats, String owner) {
        Map<String, LockInfo> locks = locksByShow.computeIfAbsent(show.getId(), id -> new HashMap<>());
        Instant now = Instant.now();
        locks.entrySet().removeIf(entry -> !entry.getValue().expiresAt.isAfter(now));

        Set<String> uniqueIds = new HashSet<>();
        for (Seat seat : seats) {
            if (!uniqueIds.add(seat.getId())) return false;
            if (show.getSeatStatus(seat.getId()) != SeatStatus.AVAILABLE) return false;
            LockInfo current = locks.get(seat.getId());
            if (current != null && !current.owner.equals(owner)) return false;
        }

        for (Seat seat : seats) {
            locks.put(seat.getId(), new LockInfo(owner, now.plus(lockDuration)));
            show.changeSeatStatus(seat.getId(), SeatStatus.AVAILABLE, SeatStatus.LOCKED);
        }
        return true;
    }

    public synchronized boolean ownsLocks(Show show, List<Seat> seats, String owner) {
        Map<String, LockInfo> locks = locksByShow.getOrDefault(show.getId(), Map.of());
        Instant now = Instant.now();
        return seats.stream().allMatch(seat -> {
            LockInfo lock = locks.get(seat.getId());
            return lock != null && lock.owner.equals(owner) && lock.expiresAt.isAfter(now)
                    && show.getSeatStatus(seat.getId()) == SeatStatus.LOCKED;
        });
    }

    public synchronized void releaseLocks(Show show, List<Seat> seats, String owner) {
        Map<String, LockInfo> locks = locksByShow.get(show.getId());
        if (locks == null) return;
        for (Seat seat : seats) {
            LockInfo lock = locks.get(seat.getId());
            if (lock != null && lock.owner.equals(owner)) {
                locks.remove(seat.getId());
                show.changeSeatStatus(seat.getId(), SeatStatus.LOCKED, SeatStatus.AVAILABLE);
            }
        }
    }

    public synchronized void confirmLocks(Show show, List<Seat> seats, String owner) {
        Map<String, LockInfo> locks = locksByShow.get(show.getId());
        if (locks == null || !ownsLocks(show, seats, owner)) {
            throw new IllegalStateException("Seat lock expired or is not owned by this customer");
        }
        for (Seat seat : seats) {
            locks.remove(seat.getId());
            if (!show.changeSeatStatus(seat.getId(), SeatStatus.LOCKED, SeatStatus.BOOKED)) {
                throw new IllegalStateException("Seat is no longer locked");
            }
        }
    }
}
