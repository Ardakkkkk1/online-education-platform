package patterns.structural.decorator;

import models.Lesson;

public abstract class LessonDecorator implements Lesson {
    protected Lesson decoratedLesson;

    public LessonDecorator(Lesson lesson) {
        this.decoratedLesson = lesson;
    }

    @Override
    public void displayContent() {
        decoratedLesson.displayContent();
    }

    @Override
    public String getTitle() {
        return decoratedLesson.getTitle();
    }

    @Override
    public String getType() {
        return decoratedLesson.getType();
    }

    @Override
    public int getDuration() {
        return decoratedLesson.getDuration();
    }
}