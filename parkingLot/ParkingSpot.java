package parkingLot.parkingLot;

import parkingLot.vehicles.Vehicle;

public abstract class ParkingSpot {
    private int spotNum;
    private boolean isOccupied;
    private Vehicle vehicle;
    private String spotType;
    private Coordinates coordinates;

    public ParkingSpot(int spotNum, String spotType, Coordinates coordinates) {
        this.spotNum = spotNum;
        this.isOccupied = false;
        this.spotType = spotType;
        this.coordinates= coordinates;
    }

    public Coordinates getCoordinates() {
        return coordinates;
    }

    public boolean isOccupied(){return isOccupied;}

    public abstract boolean canParkVehicle(Vehicle vehicle);

    public void parkVehicle(Vehicle vehicle){
        if(isOccupied) throw new IllegalStateException("spot is already occuppied");
        if(!canParkVehicle(vehicle)) throw new IllegalArgumentException("this spot is not suitable for "+ vehicle.getVehicleType());
        this.vehicle= vehicle;
        this.isOccupied= true;
    }

    public void vacate(){
        if(!isOccupied){
            throw new IllegalStateException("spot is already vacant");
        }
        this.vehicle=null;
        this.isOccupied= false;
    }

    public int getSpotNum() {
        return spotNum;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotNum=" + spotNum +
                ", isOccupied=" + isOccupied +
                ", vehicle=" + vehicle +
                ", spotType='" + spotType + '\'' +
                ", coordinates=" + coordinates +
                '}';
    }

    public String getSpotType() {
        return spotType;
    }
}
