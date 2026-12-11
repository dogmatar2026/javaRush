package level21.task06;

import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        Consumer<String> result = System.out::println;
        result.accept("Hello, method reference!");

    }
 }
