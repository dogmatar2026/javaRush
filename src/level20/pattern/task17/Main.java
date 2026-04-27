package level20.pattern.task17;

public class Main {
    public static void main(String[] args) {
        Logger consoleLogger = new ConsoleLogger();
        Logger fileLogger = new FileLogger();

        String testMessage = "Тестовое сообщение";

        // Оба вызываем одинаково, но поведение разное
        consoleLogger.log(testMessage);              // Выведет: Тестовое сообщение
        fileLogger.log(testMessage);                 // Выведет: Лог записан в файл: Тестовое сообщение


    }
}
