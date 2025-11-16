package models;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private String title;
    private String description;
    private String level;
    private List<String> modules;
    private List<String> quizzes;
    private List<Lesson> lessons;

    public Course() {
        this.modules = new ArrayList<>();
        this.quizzes = new ArrayList<>();
        this.lessons = new ArrayList<>();
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setLevel(String level) {
        this.level = level;
    }

    public void addModule(String module) {
        this.modules.add(module);
    }

    public void addQuiz(String quiz) {
        this.quizzes.add(quiz);
    }

    public void addLesson(Lesson lesson) {
        this.lessons.add(lesson);
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLevel() {
        return level;
    }

    public List<String> getModules() {
        return modules;
    }

    public List<String> getQuizzes() {
        return quizzes;
    }

    public List<Lesson> getLessons() {
        return lessons;
    }

    public void displayCourse() {
        System.out.println("Course: " + title);
        System.out.println("Description: " + description);
        System.out.println("Level: " + level);
        System.out.println("Modules: " + modules.size());
        System.out.println("Quizzes: " + quizzes.size());
        System.out.println("Lessons: " + lessons.size());
    }
}