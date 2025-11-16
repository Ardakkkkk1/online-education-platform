package models;

import constants.AppConstants;

public class ArticleLesson implements Lesson {
    private String title;
    private String content;
    private int duration;

    public ArticleLesson(String title, String content, int duration) {
        this.title = title;
        this.content = content;
        this.duration = duration;
    }

    @Override
    public void displayContent() {
        System.out.println("Article Lesson: " + title);
        System.out.println("Content: " + content);
        System.out.println("Reading time: " + duration + " minutes");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getType() {
        return "Article";
    }

    @Override
    public int getDuration() {
        return duration;
    }

    public String getContent() {
        return content;
    }
}