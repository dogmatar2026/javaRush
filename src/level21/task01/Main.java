package level21.task01;

public class Main {
    public static void main(String[] args) {
        Runnable r = () -> System.out.println("Лямбда без параметров!");
        r.run();
    }
}
