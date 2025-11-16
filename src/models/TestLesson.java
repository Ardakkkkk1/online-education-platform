package models;

import constants.AppConstants;

public class TestLesson implements Lesson {
    private String title;
    private int questionCount;
    private int duration;

    public TestLesson(String title, int questionCount, int duration) {
        this.title = title;
        this.questionCount = questionCount;
        this.duration = duration;
    }

    @Override
    public void displayContent() {
        System.out.println("Test Lesson: " + title);
        System.out.println("Questions: " + questionCount);
        System.out.println("Time limit: " + duration + " minutes");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getType() {
        return "Test";
    }

    @Override
    public int getDuration() {
        return duration;
    }

    public int getQuestionCount() {
        return questionCount;
    }
}