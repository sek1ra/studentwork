import java.util.ArrayList;
import java.util.List;

class Student extends Person implements Course {
    private final String STATUS;
    private static final List<String> ALLOWED_STATUSES = List.of("freshman", "sophomore", "junior", "senior");
    private List<String> courses;

    public Student(String n, String a, String pn, String ea, String s) {
        super(n, a, pn, ea);
        if (checkStatus(s)) {
            STATUS = s;
        } else {
            STATUS = "freshman";
        }
        courses = new ArrayList<String>();
    }

    public String getStatus() {
        return STATUS;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    private boolean checkStatus(String statusToCheck) {
        try {
            if (!ALLOWED_STATUSES.contains(statusToCheck)) {
                throw new IllegalArgumentException("Status not allowed");
            }
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public String getDetails() {
        String resultString = super.getDetails();
        resultString += "Status: " + STATUS + "\n";

        return resultString;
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