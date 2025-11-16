package models;

import constants.AppConstants;

public class VideoLesson implements Lesson {
    private String title;
    private String videoUrl;
    private int duration;

    public VideoLesson(String title, String videoUrl, int duration) {
        this.title = title;
        this.videoUrl = videoUrl;
        this.duration = duration;
    }

    @Override
    public void displayContent() {
        System.out.println("Video Lesson: " + title);
        System.out.println("Playing video from: " + videoUrl);
        System.out.println("Duration: " + duration + " minutes");
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getType() {
        return "Video";
    }

    @Override
    public int getDuration() {
        return duration;
    }

    public String getVideoUrl() {
        return videoUrl;
    }
}