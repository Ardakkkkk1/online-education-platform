package patterns.structural.facade;

import models.Course;
import models.User;
import constants.AppConstants;

public class EducationPlatformFacade {
    private ContentManager contentManager;
    private ScheduleManager scheduleManager;

    public EducationPlatformFacade() {
        this.contentManager = new ContentManager();
        this.scheduleManager = new ScheduleManager();
        System.out.println(AppConstants.WELCOME_MESSAGE);
    }

    public void registerCourse(Course course) {
        contentManager.addCourse(course);
    }

    public void enrollUser(User user, String courseTitle) {
        Course course = contentManager.getCourse(courseTitle);
        if (course != null) {
            scheduleManager.enrollInCourse(user.getEmail(), courseTitle);
        } else {
            System.out.println("Course not found: " + courseTitle);
        }
    }

    public void showUserDashboard(User user) {
        System.out.println("\nDashboard for " + user.getName());
        System.out.println(AppConstants.SEPARATOR);
        scheduleManager.displaySchedule(user.getEmail());
        System.out.println();
        contentManager.displayAllCourses();
    }

    public Course getCourse(String title) {
        return contentManager.getCourse(title);
    }

    public ContentManager getContentManager() {
        return contentManager;
    }

    public ScheduleManager getScheduleManager() {
        return scheduleManager;
    }
}