package level20.task08;

public class SmartPhone extends Appliance implements Chargeable{


    @Override
    public void charge() {
        System.out.println("Смартфон заряжается");
    }

    @Override
    public void work() {
        System.out.println("Смартфон работает");
    }
}
