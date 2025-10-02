package parkingLot.vehicles;

public class BikeVehicle extends Vehicle{
    public static final int RATE=10;
    public BikeVehicle(String licensePlate) {
        super(licensePlate, "Bike");
    }

    @Override
    public double calculateFee(int hoursStayed) {
        return hoursStayed*RATE;
    }
}
