package patterns.behavioral.observer;

import models.User;
import constants.AppConstants;

public class UserObserver implements Observer {
    private User user;

    public UserObserver(User user) {
        this.user = user;
    }

    @Override
    public void update(String message) {
        System.out.println(AppConstants.NOTIFICATION_SENT + " to " + user.getName() + ": " + message);
    }

    public User getUser() {
        return user;
    }
}