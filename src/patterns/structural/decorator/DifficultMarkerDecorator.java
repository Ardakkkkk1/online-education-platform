package patterns.structural.decorator;

import models.Lesson;
import constants.AppConstants;

public class DifficultMarkerDecorator extends LessonDecorator {

    public DifficultMarkerDecorator(Lesson lesson) {
        super(lesson);
    }

    @Override
    public void displayContent() {
        super.displayContent();
        markAsDifficult();
    }

    private void markAsDifficult() {
        System.out.println(AppConstants.DIFFICULT_MARKED);
        System.out.println("Requires advanced preparation");
    }
}