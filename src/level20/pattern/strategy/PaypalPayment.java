package level20.pattern.strategy;

public class PaypalPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Pay payPal card = "+amount);
    }
}
