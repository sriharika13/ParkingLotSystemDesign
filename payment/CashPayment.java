package parkingLot.payment;

public class CashPayment implements PaymentStrategy{
    @Override
    public void processPayment(double amount) {
        System.out.println("Procesing cash payment of Rs"+ amount);
    }
}
