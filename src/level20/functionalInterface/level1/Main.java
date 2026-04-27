package level20.functionalInterface.level1;

import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        Action action = new Action() {
            @Override
            public void act(String text) {
                System.out.println(text.toUpperCase());
            }
        };

        action.act("java");
        action.print();

        NumberPredicate isEven = new NumberPredicate() {
            @Override
            public boolean test(int n) {
                return n % 2 == 0;
            }
        };
        System.out.println(isEven.test(14));
        System.out.println(isEven.test(7));


        Predicate<Integer> isPositive = new Predicate<Integer>() {
            @Override
            public boolean test(Integer integer) {
                return integer > 0;
            }
        };

        System.out.println(isPositive.test(5));
    }


}
