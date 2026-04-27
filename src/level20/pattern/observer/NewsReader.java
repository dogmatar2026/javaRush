package level20.pattern.observer;

public class NewsReader implements Observer{
    private String name;

    public NewsReader(String name) {
        this.name = name;
    }

    @Override
    public void update(String event) {
        System.out.println(name + " get news: " + event);
    }
}
