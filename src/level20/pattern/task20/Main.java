package level20.pattern.task20;

public class Main {
    public static void main(String[] args) {
        NewsPublisher publisher = new NewsPublisher();

        // Создаем двух подписчиков с разными именами
        Person andrey = new Person("Андрей");
        Person boris = new Person("Борис");

        // Подписываем их на новости
        publisher.addSubscriber(andrey);
        publisher.addSubscriber(boris);

        // Оповещаем всех подписчиков о новой новости
        publisher.notifySubscribers("Обновление курса Java!");
    }
}
