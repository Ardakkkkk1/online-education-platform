package patterns.structural.decorator;

import models.Lesson;
import constants.AppConstants;

public class HintDecorator extends LessonDecorator {
    private String hint;

    public HintDecorator(Lesson lesson, String hint) {
        super(lesson);
        this.hint = hint;
    }

    @Override
    public void displayContent() {
        super.displayContent();
        addHint();
    }

    private void addHint() {
        System.out.println(AppConstants.HINT_ADDED + ": " + hint);
    }

    public String getHint() {
        return hint;
    }
}