# Movie Ticket Booking System - Java LLD

## Requirements
- Java 17 or later
- No external libraries required

## Run in IntelliJ IDEA Community
1. Extract the ZIP.
2. IntelliJ IDEA -> File -> Open -> select the `MovieTicketBookingLLD` folder.
3. Open `src/com/movieticket/Main.java`.
4. Click the green Run icon beside `main()`.

## Included functionality
- Movies, theatres, screens, seats and scheduled shows
- Seat availability per show
- Temporary seat locks with expiry
- Booking and payment simulation
- Confirm seats only after successful payment
- Release seat locks after failed payment
- Cancellation releases confirmed seats in this in-memory demo

## Important
This is an educational, single-process in-memory LLD demonstration. A production system must use database transactions/locking, durable payment records, payment gateway callbacks/idempotency, and distributed lock expiry to prevent double booking across multiple application instances.
