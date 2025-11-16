package patterns.structural.facade;

import models.Course;
import constants.AppConstants;
import java.util.HashMap;
import java.util.Map;

public class ScheduleManager {
    private Map<String, String> userSchedule;

    public ScheduleManager() {
        this.userSchedule = new HashMap<>();
    }

    public void enrollInCourse(String userEmail, String courseTitle) {
        userSchedule.put(userEmail, courseTitle);
        System.out.println(AppConstants.COURSE_ENROLLED + ": " + courseTitle);
    }

    public String getUserSchedule(String userEmail) {
        String course = userSchedule.get(userEmail);
        if (course != null) {
            System.out.println(AppConstants.SCHEDULE_RETRIEVED + " for " + userEmail);
            return course;
        }
        return "No courses enrolled";
    }

    public void displaySchedule(String userEmail) {
        System.out.println("Schedule for " + userEmail + ":");
        String course = userSchedule.get(userEmail);
        if (course != null) {
            System.out.println("- " + course);
        } else {
            System.out.println("No courses enrolled yet");
        }
    }
}