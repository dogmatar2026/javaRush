package level20.pattern.strategy;

public class CreditCardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount) {
        System.out.println("Pay bank card = "+amount);
    }
}
