package patterns.behavioral.strategy;

import models.Course;
import models.User;
import constants.AppConstants;
import java.util.ArrayList;
import java.util.List;

public class DifficultyBasedStrategy implements RecommendationStrategy {

    @Override
    public List<Course> recommend(User user, List<Course> availableCourses) {
        List<Course> recommendations = new ArrayList<>();
        System.out.println(AppConstants.RECOMMENDATION_GENERATED + " " + AppConstants.DIFFICULTY_BASED);

        String userLevel = user.getSkillLevel();
        if (userLevel == null) {
            userLevel = AppConstants.COURSE_BEGINNER;
        }

        for (Course course : availableCourses) {
            if (course.getLevel().equalsIgnoreCase(userLevel)) {
                recommendations.add(course);
            }
        }

        if (recommendations.isEmpty()) {
            System.out.println("No courses matching skill level, showing beginner courses");
            for (Course course : availableCourses) {
                if (course.getLevel().equalsIgnoreCase(AppConstants.COURSE_BEGINNER)) {
                    recommendations.add(course);
                }
            }
        }

        return recommendations;
    }
}