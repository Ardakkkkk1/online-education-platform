package patterns.behavioral.strategy;

import models.Course;
import models.User;
import java.util.List;

public interface RecommendationStrategy {
    List<Course> recommend(User user, List<Course> availableCourses);
}