package parkingLot.gates;

import parkingLot.parkingLot.ParkingLot;
import parkingLot.parkingLot.ParkingSpot;
import parkingLot.parkingLot.Ticket;
import parkingLot.payment.PaymentService;
import parkingLot.vehicles.Vehicle;

public class ExitGate {
    ParkingLot parkingLot;
    PaymentService paymentService;

    public ExitGate(ParkingLot parkingLot, PaymentService paymentService) {
        this.parkingLot = parkingLot;
        this.paymentService = paymentService;
    }

    public void processExit(int spotNum, int hoursStayed){
        ParkingSpot spot= parkingLot.getSpotByNumber(spotNum);

        Vehicle v= spot.getVehicle();
        double fee= v.calculateFee(hoursStayed);
        paymentService.processPayment(fee);
        parkingLot.vacateSpot(v.getLicensePlate());
        System.out.println("spot vacated successfully");
    }
}
