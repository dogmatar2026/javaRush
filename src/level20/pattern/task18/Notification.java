package level20.pattern.task18;

public class Notification {
    private MessageSender emailSender;

    public Notification(MessageSender emailSender) {
        this.emailSender = emailSender;
    }

    public void notifyUser(String text){
        emailSender.send(text);
    }
}
