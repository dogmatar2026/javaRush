package level20.functionalInterface.task15;

import java.util.function.Predicate;
/*Вы создаёте модуль для валидации пользовательского ввода, и одна из стандартных проверок — это длина введённого текста. Java предоставляет для таких задач готовые, удобные инструменты.

В основной части вашей программы объявите переменную типа Predicate<String> (это стандартный функциональный интерфейс из пакета java.util.function). Присвойте этой переменной лямбда-выражение, которое будет проверять, является ли строка "длинной": оно должно возвращать true, если длина строки больше 5 символов.

Продемонстрируйте работу вашего Predicate для двух примеров: строки "Java" (которая должна быть "недостаточно длинной") и строки "FunctionalInterface" (которая должна быть "длинной"), выведите результаты этих проверок на экран.*/
public class Main {
    public static void main(String[] args) {
        Predicate<String>  stringPredicate = s -> s.length() > 5;
        System.out.println(stringPredicate.test("Java"));
        System.out.println(stringPredicate.test("FunctionalInterface"));
    }
}
