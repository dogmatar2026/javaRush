package level21.task05;

import java.util.function.Function;
import java.util.function.IntFunction;

public class Main {
    public static void main(String[] args) {
        //Использовать ссылку на статический метод, например: IntFunction<String> converter = Integer::toHexString; Затем применять converter.apply(255) для преобразования.
        //Integer.toHexString(255)
        IntFunction<String> toHexString = Integer::toHexString;
        System.out.println(toHexString.apply(255));

    }
}
