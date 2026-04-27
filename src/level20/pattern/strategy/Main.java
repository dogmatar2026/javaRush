package level20.pattern.strategy;

public class Main {
    /*Strategy — паттерн, позволяющий выбрать алгоритм поведения во время выполнения, не меняя клиентский код.*/
    public static void main(String[] args) {
        OnlineStore onlineStore = new OnlineStore();
        onlineStore.setPaymentStrategy(new CreditCardPayment());
        onlineStore.checkout(1000);


        onlineStore.setPaymentStrategy(new PaypalPayment());
        onlineStore.checkout(2000);


    }
}
