package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

import java.util.List;

public class ParkingLot {
    List<ParkingFloor> floors;

    public ParkingLot(List<ParkingFloor> floors) {
        this.floors = floors;
    }

    public List<ParkingFloor> getFloors() {
        return floors;
    }

    public ParkingSpot findAvailableSpot(String vehicleType){
        for(ParkingFloor floor: floors){
            ParkingSpot spot= floor.findNearestAvailableSpot(vehicleType, new Coordinates(0,0));
            if(spot!=null){
                return spot;
            }
        }
        return null;
    }

    public ParkingSpot parkVehicle(Vehicle v){
        ParkingSpot spot= findAvailableSpot(v.getVehicleType());
        if(spot!=null) {
            parkVehicle(v, spot.getSpotNum());
            System.out.println(v.getLicensePlate()+ " parked sucessfully in spot: "+ spot.getCoordinates());
            return spot;
        }
        System.out.println("no parking spot avilable for "+ v.getLicensePlate());
        return null;
    }

    public void parkVehicle(Vehicle vehicle, int spotNum) {
        // 1. Check if vehicle already parked
        for(ParkingFloor floor: floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isOccupied() &&
                        spot.getVehicle().getLicensePlate().equals(vehicle.getLicensePlate())) {
                    throw new IllegalStateException("Vehicle with license "
                            + vehicle.getLicensePlate() + " is already parked at spot " + spot.getSpotNum());
                }
            }
            // 2. Find the desired spot
            ParkingSpot target = floor.getSpots().stream()
                    .filter(s -> s.getSpotNum() == spotNum)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("No such spot"));

            // 3. Let the spot validate itself
            target.parkVehicle(vehicle);
        }
    }

    public void vacateSpot(String licensePlate){
        for(ParkingFloor floor: floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isOccupied() &&
                        spot.getVehicle().getLicensePlate().equals(licensePlate)) {
                    spot.vacate();
                    return;
                }
            }
        }
        throw new IllegalStateException("No vehicle with license " + licensePlate + " found in lot");
    }
    public ParkingSpot getSpotByNumber(int spotNumber) {
        for (ParkingFloor floor : floors) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.getSpotNum() == spotNumber) {
                    return spot;
                }
            }
        }
        return null; // Spot not found
    }
}
