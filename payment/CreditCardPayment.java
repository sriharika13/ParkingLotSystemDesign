package parkingLot.payment;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing payment by Credit card of Rs"+ amount);
    }
}
