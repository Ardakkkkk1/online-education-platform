package patterns.structural.decorator;

import models.Lesson;
import constants.AppConstants;

public class TimerDecorator extends LessonDecorator {
    private int timeLimit;

    public TimerDecorator(Lesson lesson, int timeLimit) {
        super(lesson);
        this.timeLimit = timeLimit;
    }

    @Override
    public void displayContent() {
        super.displayContent();
        addTimer();
    }

    private void addTimer() {
        System.out.println(AppConstants.TIMER_ADDED + ": " + timeLimit + " minutes");
    }

    public int getTimeLimit() {
        return timeLimit;
    }
}