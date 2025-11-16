package patterns.behavioral.strategy;

import models.Course;
import models.User;
import java.util.List;

public class RecommendationEngine {
    private RecommendationStrategy strategy;

    public RecommendationEngine(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(RecommendationStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Course> getRecommendations(User user, List<Course> availableCourses) {
        return strategy.recommend(user, availableCourses);
    }

    public void displayRecommendations(User user, List<Course> availableCourses) {
        List<Course> recommendations = getRecommendations(user, availableCourses);
        System.out.println("\nRecommendations for " + user.getName() + ":");
        for (Course course : recommendations) {
            System.out.println("- " + course.getTitle() + " (" + course.getLevel() + ")");
        }
    }
}