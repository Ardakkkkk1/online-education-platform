package patterns.behavioral.strategy;

import models.Course;
import models.User;
import constants.AppConstants;
import java.util.ArrayList;
import java.util.List;

public class InterestBasedStrategy implements RecommendationStrategy {

    @Override
    public List<Course> recommend(User user, List<Course> availableCourses) {
        List<Course> recommendations = new ArrayList<>();
        System.out.println(AppConstants.RECOMMENDATION_GENERATED + " " + AppConstants.INTEREST_BASED);

        for (Course course : availableCourses) {
            for (String interest : user.getInterests()) {
                if (course.getTitle().toLowerCase().contains(interest.toLowerCase()) ||
                        course.getDescription().toLowerCase().contains(interest.toLowerCase())) {
                    recommendations.add(course);
                    break;
                }
            }
        }

        if (recommendations.isEmpty()) {
            System.out.println("No specific interest matches found, showing all courses");
            recommendations.addAll(availableCourses);
        }

        return recommendations;
    }
}