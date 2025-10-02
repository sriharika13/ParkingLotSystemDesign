package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

import java.time.LocalDateTime;

public class Ticket {
    private ParkingSpot parkingSpot;
    private Vehicle vehicle;
    private LocalDateTime startTime;

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public Ticket(ParkingSpot parkingSpot, Vehicle vehicle) {
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.startTime = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "parkingSpot=" + parkingSpot +
                ", vehicle=" + vehicle +
                ", startTime=" + startTime +
                '}';
    }
}
