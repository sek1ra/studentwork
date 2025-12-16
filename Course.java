import java.util.List;

public interface Course {
    List<String> ALLOWED_COURSES = List.of("CSC100", "CSC200", "CSC330", "CSC340", "CSC325", "CSC335");

    boolean hasCourse(String course);
    void addCourse(String course);
    void removeCourse(String course);

    default boolean isValidName(String course) {
        return ALLOWED_COURSES.contains(course);
    }

    default boolean checkCourses(List<String> coursesToCheck) {
        try {
            for (String courseToCheck : coursesToCheck) {
                if (!ALLOWED_COURSES.contains(courseToCheck)) {
                    throw new IllegalArgumentException("Course not allowed");
                }
            }
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
}