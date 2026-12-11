package level21.task07;

import javax.print.DocFlavor;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    /*        // Создаем список строк с фруктами


        // Сортируем список по алфавиту, используя ссылку на метод сравнения строк


        // Выводим каждый фрукт на новой строке*/
    public static void main(String[] args) {
        List<String> strs = Arrays.asList("яблоко", "банан", "груша");
        strs.sort(Comparator.comparing(s->s));
        strs.forEach(System.out::println);

        strs.sort(String::compareTo);
        strs.forEach(System.out::println);
    }
}
