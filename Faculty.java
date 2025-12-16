import java.time.LocalDate;
import java.util.List;

class Faculty extends Employee implements Course {
    private List<String> courses;

    public Faculty(String n, String a, String pn, String ea, String o, double s, LocalDate hd, List<String> cs) {
        super(n, a, pn, ea, o, s, hd);

        if (checkCourses(cs)) {
            courses = cs;
        }
    }

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;       
    }

    @Override
    public boolean hasCourse(String course) {
        for (String c : courses) {
            if (c.equals(course)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addCourse(String course) {
        if (ALLOWED_COURSES.contains(course) && !courses.contains(course)) {
            courses.add(course);
        }
    }

    @Override
    public void removeCourse(String course) {
        courses.remove(course);
    }
}