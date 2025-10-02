package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    public List<ParkingSpot> getSpots() {
        return spots;
    }

    private List<ParkingSpot> spots;
    private int floorNum;

    public ParkingFloor(int floorNum, int numOfCarSpots, int numOfBikeSpots) {
        this.floorNum = floorNum;
        this.spots= new ArrayList<>();

        for(int i=0; i<numOfCarSpots; i++){
            Coordinates coords= new Coordinates(i, 0);
            this.spots.add(new CarParkingSpot(i+1, coords));
        }
        for(int i=0; i<numOfBikeSpots; i++){
            Coordinates coords= new Coordinates(i, 1);
            this.spots.add(new BikeParkingSpot(numOfCarSpots+ i+1, coords));
        }
    }
    ParkingSpot findNearestAvailableSpot(String vehicleType, Coordinates entranceLocation){
        ParkingSpot nearestSpot= null;
        double minDist= Double.MAX_VALUE;
        for(ParkingSpot spot: getSpots()){
            if(!spot.isOccupied() && spot.getSpotType().equalsIgnoreCase(vehicleType)){
                double dist= calculateDist(spot.getCoordinates(), entranceLocation);
                System.out.println(dist);
                if(minDist> dist){
                    minDist= dist;
                    nearestSpot= spot;
                }
            }
        }
        return nearestSpot;
    }

    private double calculateDist(Coordinates spot, Coordinates entrance){
        int x= spot.getX()- entrance.getX();
        int y= spot.getY()- entrance.getY();

        double dist= Math.sqrt(x*x + y*y);
        return dist;
    }
}
