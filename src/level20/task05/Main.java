package level20.task05;

public class Main {
    public static void main(String[] args) {
        Movable car = new Car(); // полиморфный тип: обращаемся через интерфейс
        car.move();
    }
}
