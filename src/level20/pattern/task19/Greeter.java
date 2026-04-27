package level20.pattern.task19;

public class Greeter {
    private GreetingStrategy greetingStrategy;

    public void setStrategy(GreetingStrategy greetingStrategy) {
        this.greetingStrategy = greetingStrategy;
    }

    public void greet(String name) {
        greetingStrategy.greet(name);
    }
}
