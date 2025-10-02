package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

public class BikeParkingSpot extends ParkingSpot{
    public BikeParkingSpot(int spotNum, Coordinates coordinates) {
        super(spotNum, "Bike", coordinates);
    }

    @Override
    public boolean canParkVehicle(Vehicle vehicle) {
        return "Bike".equalsIgnoreCase(vehicle.getVehicleType());
    }
}
