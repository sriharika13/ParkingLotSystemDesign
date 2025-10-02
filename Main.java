package parkingLot;

import parkingLot.gates.EntranceGate;
import parkingLot.gates.ExitGate;
import parkingLot.parkingLot.ParkingFloor;
import parkingLot.parkingLot.ParkingLot;
import parkingLot.parkingLot.ParkingSpot;
import parkingLot.parkingLot.Ticket;
import parkingLot.payment.PaymentService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc= new Scanner(System.in);
    static void showMenu(){
        System.out.println("pl choose an option form below");
        System.out.println("1. Park the vehicle");
        System.out.println("2. vacat the vehicle");
        System.out.println("3. Exit Menu");
    }
    static void parkVehicle(EntranceGate entranceGate){
        entranceGate.processEntrance();
    }
    static void vacatSpot(ExitGate exitGate){
        System.out.println("Enter the spot number to vacate: ");
        int spotNumber = sc.nextInt();
        System.out.println("enter number of hours stayed-");
        int hoursStayed= sc.nextInt();
        exitGate.processExit(spotNumber, hoursStayed);
    }
    public static void main(String[]args){
        ParkingFloor floor1= new ParkingFloor(1, 1, 2);
        ParkingFloor floor2= new ParkingFloor(2, 1, 2);
        List<ParkingFloor> floors= new ArrayList<>();
        floors.add(floor1);
        floors.add(floor2);
        ParkingLot parkingLot= new ParkingLot(floors);

        PaymentService paymentService= new PaymentService(sc);
        EntranceGate entranceGate= new EntranceGate(parkingLot);
        ExitGate exitGate= new ExitGate(parkingLot, paymentService);

        System.out.println("welcome ot parkign lot");
        showMenu();
        boolean exit= false;
        while(!exit){
            int choice= sc.nextInt();
            switch (choice){
                case 1:
                    parkVehicle(entranceGate);
                    break;
                case 2:
                    vacatSpot(exitGate);
                    break;
                case 3:
                    exit= true;
                    break;
                default:
                    System.out.println("invalid choice");
                    break;
            }
            if (!exit) showMenu();
        }
        sc.close();
    }
}
