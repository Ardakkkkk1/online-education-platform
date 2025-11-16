package patterns.structural.facade;

import models.Course;
import models.Lesson;
import constants.AppConstants;
import java.util.ArrayList;
import java.util.List;

public class ContentManager {
    private List<Course> courses;

    public ContentManager() {
        this.courses = new ArrayList<>();
    }

    public void addCourse(Course course) {
        courses.add(course);
        System.out.println(AppConstants.CONTENT_LOADED + ": " + course.getTitle());
    }

    public Course getCourse(String title) {
        for (Course course : courses) {
            if (course.getTitle().equals(title)) {
                return course;
            }
        }
        return null;
    }

    public List<Course> getAllCourses() {
        return courses;
    }

    public void displayAllCourses() {
        System.out.println("Available Courses:");
        for (Course course : courses) {
            System.out.println("- " + course.getTitle() + " (" + course.getLevel() + ")");
        }
    }
}