package patterns.behavioral.observer;

public interface NotificationSubject {
    void registerObserver(Observer observer);
    void removeObserver(Observer observer);
    void notifyObservers(String message);
}