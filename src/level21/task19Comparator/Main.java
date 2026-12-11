package level21.task19Comparator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Создаем список товаров с разными названиями и ценами
        List<Product> products = new ArrayList<>();
        products.add(new Product("Телевизор", 55000));
        products.add(new Product("Телефон", 35000));
        products.add(new Product("Ноутбук", 80000));

        // Временная сортировка по названию.
        products.sort(new Comparator<Product>() {
            @Override
            public int compare(Product product, Product t1) {
                return product.getName().compareTo(t1.getName());
            }
        });


        // Вывод отсортированного списка (по алфавиту названий)
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
