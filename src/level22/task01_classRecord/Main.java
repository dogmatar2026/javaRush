package level22.task01;

public class Main {
    public static void main(String[] ars) {
        BookCard favorite = new BookCard("Мастер и Маргарита", "Михаил Булгаков");

        // Выводим все детали книги на экран
        System.out.println("Название: " + favorite.title());
        System.out.println("Автор: " + favorite.author());

    }
}
