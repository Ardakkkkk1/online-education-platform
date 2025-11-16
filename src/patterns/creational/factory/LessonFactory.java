package patterns.creational.factory;

import models.Lesson;
import models.VideoLesson;
import models.TestLesson;
import models.ArticleLesson;
import constants.AppConstants;

public class LessonFactory {

    public static Lesson createLesson(LessonType type, String title, String parameter, int duration) {
        Lesson lesson = null;

        switch (type) {
            case VIDEO:
                lesson = new VideoLesson(title, parameter, duration);
                System.out.println(AppConstants.VIDEO_LESSON_CREATED + ": " + title);
                break;

            case TEST:
                int questionCount = Integer.parseInt(parameter);
                lesson = new TestLesson(title, questionCount, duration);
                System.out.println(AppConstants.TEST_LESSON_CREATED + ": " + title);
                break;

            case ARTICLE:
                lesson = new ArticleLesson(title, parameter, duration);
                System.out.println(AppConstants.ARTICLE_LESSON_CREATED + ": " + title);
                break;

            default:
                System.out.println(AppConstants.INVALID_LESSON_TYPE);
        }

        return lesson;
    }

    public static Lesson createVideoLesson(String title, String videoUrl) {
        return createLesson(LessonType.VIDEO, title, videoUrl, AppConstants.DEFAULT_VIDEO_DURATION);
    }

    public static Lesson createTestLesson(String title, int questionCount) {
        return createLesson(LessonType.TEST, title, String.valueOf(questionCount), AppConstants.DEFAULT_QUIZ_DURATION);
    }

    public static Lesson createArticleLesson(String title, String content) {
        return createLesson(LessonType.ARTICLE, title, content, AppConstants.DEFAULT_READING_DURATION);
    }
}