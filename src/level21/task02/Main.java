package level21.task02;

import java.util.function.Consumer;
/*        // Обработчик текста: принимает строку и печатает её в верхнем регистре.
        // Используем стандартный функциональный интерфейс Consumer<String>.*/
public class Main {
    public static void main(String[] args) {
        Consumer<String> consumer = s -> System.out.println(s.toUpperCase());
        consumer.accept("java");

    }
}
