package level20.pattern.task19;

public class Main {
    public static void main(String[] args) {
        Greeter greeter = new Greeter();

        // Сначала используем дружелюбную стратегию
        greeter.setStrategy(new FriendlyGreeting());
        greeter.greet("Вася");

        // Затем переключаемся на формальную стратегию
        greeter.setStrategy(new FormalGreeting());
        greeter.greet("Вася");
    }
}
