package level20.pattern.observer;
// Интерфейс субъекта
public interface Subject {
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String event);
}
