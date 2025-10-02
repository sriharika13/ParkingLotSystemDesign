package parkingLot.vehicles;

//simple factory method
public class VehicleFactory {
    public static Vehicle createVehicle(String vehicleType, String licensePlate){
        if(vehicleType.equalsIgnoreCase("Car")){
            return new CarVehicle(licensePlate);
        }else if(vehicleType.equalsIgnoreCase(("Bike"))){
            return new BikeVehicle(licensePlate);
        }
        return null;

        //main method-
//        Vehicle car = VehicleFactory.createVehicle("car", "12345");
//        car.calcuateFee(1);  // Output" rate*1hour

        //factory desgin pattern- will delegate which bject to create to sublcasses
//        abstract Product createProduct();  // Factory Method
//
//        void someOperation() {
//            Product p = createProduct();
//            p.use();
//        }


        //in subclasses-
//        class ConcreteCreatorA extends Creator {
//            Product createProduct() { return new ConcreteProductA(); }
//        }
//
//        class ConcreteCreatorB extends Creator {
//            Product createProduct() { return new ConcreteProductB(); }
//        }

        //in main method-
        // Creator creatorA = new ConcreteCreatorA();
        // creatorA.someOperation();  // Output: Using Product A
    }
}
