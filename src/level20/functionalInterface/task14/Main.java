package level20.functionalInterface.task14;

public class Main {
    public static void main(String[] args) {
        NumberChecker numberChecker = n -> n > 100;
        System.out.println(numberChecker.check(300));
    }
}
