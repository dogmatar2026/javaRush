package level20.pattern.task18;


public class Main {
    public static void main(String[] args) {
        MessageSender emailSender = new EmailSender();
        Notification notification = new Notification(emailSender);

        // Тестируем отправку уведомления
        notification.notifyUser("Привет!"); // Ожидаемый вывод: "Email отправлен: Привет!"

    }
}
