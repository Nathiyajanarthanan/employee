# Parking Lot LLD (Java)

A beginner-friendly, runnable low-level design implementation of a parking lot.

## Requirements
- Java 17 or later
- Maven (optional; the source can also be run directly from an IDE)

## Project structure
```text
ParkingLotLLD/
├── pom.xml
└── src/main/java/com/parking/
    ├── Main.java
    ├── ParkingLot.java
    ├── ParkingFloor.java
    ├── ParkingSpot.java
    ├── ParkingTicket.java
    ├── enums/
    │   ├── SpotType.java
    │   └── VehicleType.java
    └── vehicle/
        ├── Vehicle.java
        ├── Bike.java
        ├── Car.java
        └── Truck.java
```

## Run
From this folder:
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.parking.Main"
```
If the Maven exec plugin is not configured in your environment, run `com.parking.Main` directly from your IDE.

## Design notes
- A `Vehicle` is an abstract base class; `Bike`, `Car`, and `Truck` are concrete vehicle types.
- `ParkingLot` coordinates parking and unparking.
- `ParkingFloor` searches for a compatible free spot.
- `ParkingTicket` records entry time and calculates the fee when the vehicle exits.
- Allocation is synchronized at the `ParkingLot` level to avoid two concurrent requests taking the same spot.
- Bikes may use any spot, cars use compact or large spots, and trucks use large spots in this sample policy.
- The sample fee is ₹30 per started hour, with a one-hour minimum. Change this policy as needed.
