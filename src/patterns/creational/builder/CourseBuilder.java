package patterns.creational.builder;

import models.Course;
import models.Lesson;
import constants.AppConstants;

public class CourseBuilder {
    private Course course;

    public CourseBuilder() {
        this.course = new Course();
    }

    public CourseBuilder setTitle(String title) {
        course.setTitle(title);
        System.out.println(AppConstants.COURSE_TITLE_SET + ": " + title);
        return this;
    }

    public CourseBuilder setDescription(String description) {
        course.setDescription(description);
        return this;
    }

    public CourseBuilder setLevel(String level) {
        course.setLevel(level);
        return this;
    }

    public CourseBuilder addModule(String module) {
        course.addModule(module);
        System.out.println(AppConstants.MODULE_ADDED + ": " + module);
        return this;
    }

    public CourseBuilder addQuiz(String quiz) {
        course.addQuiz(quiz);
        System.out.println(AppConstants.QUIZ_ADDED + ": " + quiz);
        return this;
    }

    public CourseBuilder addLesson(Lesson lesson) {
        course.addLesson(lesson);
        return this;
    }

    public Course build() {
        System.out.println(AppConstants.COURSE_CREATED + ": " + course.getTitle());
        return course;
    }

    public void reset() {
        this.course = new Course();
    }
}