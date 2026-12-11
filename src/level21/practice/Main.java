package level21.practice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class Main {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6,8);
        nums.stream().filter(r->r % 2 == 0).forEach(r-> System.out.println("Even: "+ r));


        Function<String, String> capitalize = s -> s.toUpperCase();
        System.out.println(capitalize.apply("ture"));


        StringTransformer transformer = s -> s + "!";
        System.out.println(transformer.transform("TTT"));
    }


    @FunctionalInterface
    interface StringTransformer{
        String transform(String s);
    }
}
