package level20.pattern.observer;

public class Main {
    /*Observer — паттерн, который позволяет объекту (наблюдаемому) оповещать другие объекты (наблюдателей) об изменениях своего состояния.*/
    public static void main(String[] args) {
        NewsAgency newsAgency = new NewsAgency();

        Observer alics = new NewsReader("alics");
        Observer bob = new NewsReader("bob");

        newsAgency.addObserver(alics);
        newsAgency.addObserver(bob);

        newsAgency.notifyObservers("new Version Java");

        newsAgency.removeObserver(bob);

        newsAgency.notifyObservers("next news");


    }
}
