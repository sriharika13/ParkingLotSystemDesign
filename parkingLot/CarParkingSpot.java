package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

public class CarParkingSpot extends ParkingSpot{
    public CarParkingSpot(int spotNum, Coordinates coordinates) {
        super(spotNum, "Car", coordinates);
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle) {
        return "Car".equalsIgnoreCase(vehicle.getVehicleType());
    }
}
