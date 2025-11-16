import models.*;
import patterns.creational.builder.CourseBuilder;
import patterns.creational.factory.LessonFactory;
import patterns.creational.factory.LessonType;
import patterns.structural.decorator.*;
import patterns.structural.facade.EducationPlatformFacade;
import patterns.behavioral.strategy.*;
import patterns.behavioral.observer.*;
import constants.AppConstants;

public class Main {

    public static void main(String[] args) {
        System.out.println(AppConstants.DEMO_START);
        System.out.println(AppConstants.SEPARATOR);

        // Initialize the platform using Facade Pattern
        EducationPlatformFacade platform = new EducationPlatformFacade();
        System.out.println(AppConstants.SEPARATOR);

        // Create users
        User student1 = new User("John Smith", "john@email.com");
        student1.addInterest(AppConstants.PREFERENCE_PROGRAMMING);
        student1.setSkillLevel(AppConstants.COURSE_BEGINNER);

        User student2 = new User("Sarah Johnson", "sarah@email.com");
        student2.addInterest(AppConstants.PREFERENCE_DATA_SCIENCE);
        student2.setSkillLevel(AppConstants.COURSE_INTERMEDIATE);

        // Demonstrate Builder Pattern - Create customizable courses
        System.out.println("\n1. BUILDER PATTERN - Creating Courses");
        System.out.println(AppConstants.SEPARATOR);

        CourseBuilder builder = new CourseBuilder();
        Course javaCourse = builder
                .setTitle("Java Programming Fundamentals")
                .setDescription("Learn Java from scratch")
                .setLevel(AppConstants.COURSE_BEGINNER)
                .addModule("Introduction to Java")
                .addModule("Object-Oriented Programming")
                .addModule("Collections Framework")
                .addQuiz("Java Basics Quiz")
                .addQuiz("OOP Concepts Quiz")
                .build();

        builder.reset();
        Course dataScienceCourse = builder
                .setTitle("Data Science with Python")
                .setDescription("Master data analysis and machine learning")
                .setLevel(AppConstants.COURSE_INTERMEDIATE)
                .addModule("Python Basics")
                .addModule("Data Analysis")
                .addModule("Machine Learning")
                .addQuiz("Python Quiz")
                .build();

        // Demonstrate Factory Pattern - Create different lesson types
        System.out.println("\n2. FACTORY PATTERN - Creating Lessons");
        System.out.println(AppConstants.SEPARATOR);

        Lesson videoLesson = LessonFactory.createVideoLesson(
                "Introduction to Variables",
                "https://example.com/java-variables"
        );

        Lesson testLesson = LessonFactory.createTestLesson(
                "Java Basics Assessment",
                20
        );

        Lesson articleLesson = LessonFactory.createArticleLesson(
                "Understanding OOP Principles",
                "Object-oriented programming is a paradigm..."
        );

        javaCourse.addLesson(videoLesson);
        javaCourse.addLesson(testLesson);
        javaCourse.addLesson(articleLesson);

        // Demonstrate Decorator Pattern - Enhance lessons
        System.out.println("\n3. DECORATOR PATTERN - Enhancing Lessons");
        System.out.println(AppConstants.SEPARATOR);

        Lesson basicLesson = LessonFactory.createVideoLesson(
                "Advanced Java Concepts",
                "https://example.com/advanced-java"
        );

        Lesson decoratedLesson = new TimerDecorator(basicLesson, 45);
        decoratedLesson = new HintDecorator(decoratedLesson, "Review the previous module first");
        decoratedLesson = new DifficultMarkerDecorator(decoratedLesson);

        System.out.println("\nDisplaying decorated lesson:");
        decoratedLesson.displayContent();

        // Register courses with platform
        platform.registerCourse(javaCourse);
        platform.registerCourse(dataScienceCourse);

        // Demonstrate Facade Pattern - Simplified platform access
        System.out.println("\n4. FACADE PATTERN - Platform Management");
        System.out.println(AppConstants.SEPARATOR);

        platform.enrollUser(student1, "Java Programming Fundamentals");
        platform.enrollUser(student2, "Data Science with Python");

        platform.showUserDashboard(student1);

        // Demonstrate Strategy Pattern - Different recommendation algorithms
        System.out.println("\n5. STRATEGY PATTERN - Course Recommendations");
        System.out.println(AppConstants.SEPARATOR);

        RecommendationEngine recommendationEngine = new RecommendationEngine(
                new InterestBasedStrategy()
        );

        System.out.println("\nInterest-based recommendations:");
        recommendationEngine.displayRecommendations(
                student1,
                platform.getContentManager().getAllCourses()
        );

        recommendationEngine.setStrategy(new DifficultyBasedStrategy());
        System.out.println("\nDifficulty-based recommendations:");
        recommendationEngine.displayRecommendations(
                student2,
                platform.getContentManager().getAllCourses()
        );

        // Demonstrate Observer Pattern - Live notifications
        System.out.println("\n6. OBSERVER PATTERN - Notifications System");
        System.out.println(AppConstants.SEPARATOR);

        NotificationManager notificationManager = new NotificationManager();

        UserObserver observer1 = new UserObserver(student1);
        UserObserver observer2 = new UserObserver(student2);

        notificationManager.registerObserver(observer1);
        notificationManager.registerObserver(observer2);

        System.out.println("\nSending notifications:");
        notificationManager.sendAssignmentGradedNotification();
        notificationManager.sendDeadlineNotification("Java Programming Fundamentals");
        notificationManager.sendNewContentNotification("Advanced Java Module");

        // Final summary
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println(AppConstants.DEMO_END);
        System.out.println(AppConstants.SEPARATOR);

        System.out.println("\nAll 6 Design Patterns Demonstrated:");
        System.out.println("1. Builder Pattern - Customizable course creation");
        System.out.println("2. Factory Pattern - Different lesson types");
        System.out.println("3. Decorator Pattern - Enhanced lesson features");
        System.out.println("4. Facade Pattern - Simplified platform interface");
        System.out.println("5. Strategy Pattern - Flexible recommendations");
        System.out.println("6. Observer Pattern - Real-time notifications");
    }
}