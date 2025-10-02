package parkingLot.gates;

import parkingLot.parkingLot.ParkingLot;
import parkingLot.parkingLot.ParkingSpot;
import parkingLot.parkingLot.Ticket;
import parkingLot.vehicles.Vehicle;
import parkingLot.vehicles.VehicleFactory;

import java.util.Scanner;

public class EntranceGate {
    private ParkingLot parkingLot;

    public Ticket getTicket() {
        return ticket;
    }

    private Ticket ticket;

    public EntranceGate(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }
    public void processEntrance(){
        Scanner scanner= new Scanner(System.in);
        System.out.println("enter vehicle license plate ");
        String licenseNum= scanner.next();
        System.out.println("enter vehicle type(Car or Bike)");
        String vehicleType= scanner.next();
        Vehicle v= VehicleFactory.createVehicle(vehicleType, licenseNum);
        if(v==null) {
            System.out.println("enter valid type- car or bike only");
            return;
        }
        ParkingSpot spot= parkingLot.parkVehicle(v);
        if(spot!=null){
            this.ticket= generateTicket(spot, v);
            System.out.println("Ticket created and vehicle successfully parked");
        }else{
            System.out.println("so space available");
        }
    }

    Ticket generateTicket(ParkingSpot spot, Vehicle v){
        this.ticket= new Ticket(spot, v);
        return ticket;
    }
}
