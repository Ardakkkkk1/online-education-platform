package patterns.behavioral.observer;

import constants.AppConstants;
import java.util.ArrayList;
import java.util.List;

public class NotificationManager implements NotificationSubject {
    private List<Observer> observers;

    public NotificationManager() {
        this.observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer observer) {
        observers.add(observer);
        System.out.println(AppConstants.OBSERVER_REGISTERED);
    }

    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
        System.out.println(AppConstants.OBSERVER_REMOVED);
    }

    @Override
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }

    public void sendAssignmentGradedNotification() {
        notifyObservers(AppConstants.ASSIGNMENT_GRADED);
    }

    public void sendDeadlineNotification(String courseName) {
        notifyObservers(AppConstants.DEADLINE_APPROACHING + " for " + courseName);
    }

    public void sendNewContentNotification(String contentTitle) {
        notifyObservers(AppConstants.NEW_CONTENT_AVAILABLE + ": " + contentTitle);
    }
}