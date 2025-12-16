import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class Staff extends Employee implements Course {
    private String title;
    private final static List<String> ALLOWED_TITLES = List.of("Education Coordinator", "Registrar", "Program Manager", "Assistant", "Support Staff");
    private List<String> supportedCourses;

    public Staff() {
        super("Unknown", "", "", "", "", 0.0, LocalDate.now());
        title = "Support Staff";
        supportedCourses = new ArrayList<>();
    }

    public Staff(String n, String a, String pn, String ea, String o, double s, LocalDate hd, String t) {
        super(n, a, pn, ea, o, s, hd);
        if (checkTitle(t)) {
            title = t;
        }
        supportedCourses = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setCourses(List<String> courses) {
        this.supportedCourses = courses;   
    }

    public void setTitle(String t) {
        if (checkTitle(t)) {
            title = t;
        }
    }

    private boolean checkTitle(String titleToCheck) {
        try {
            if (!ALLOWED_TITLES.contains(titleToCheck)) {
                throw new IllegalArgumentException("Title not allowed");
            }
            return true;
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public String getDetails() {
        String resultString = super.getDetails();
        resultString += "Title: " + title + "\n";

        return resultString;
    }

    @Override
    public boolean hasCourse(String course) {
        for (String c : supportedCourses) {
            if (c.equals(course)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void addCourse(String course) {
        if (ALLOWED_COURSES.contains(course) && !supportedCourses.contains(course)) {
            supportedCourses.add(course);
        }
    }

    @Override
    public void removeCourse(String course) {
        supportedCourses.remove(course);
    }
}