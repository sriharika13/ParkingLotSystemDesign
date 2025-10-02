package parkingLot.vehicles;

public class CarVehicle extends Vehicle{
    private static final double RATE= 20.0;

    public CarVehicle(String licensePlate) {
        super(licensePlate, "Car");
    }

    @Override
    public double calculateFee(int hoursStayed) {
        return hoursStayed*RATE;
    }
}
