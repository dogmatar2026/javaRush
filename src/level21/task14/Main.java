package level21.task14;

public class Main {
    public static void main(String[] args) {
        Printer printer = new ConsolePrinter();

        // Используем статический метод интерфейса для вывода приветствия
        Printer.printHello(printer);
    }
}
