import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

class TestFinal {
    public static void main(String[] args) {
        //Print employees list
        Faculty faculty1 = new Faculty("Samantha Blake", "456 Elm St", "444-5678", "samantha.blake@univ.edu", "Office 101", 50000, LocalDate.of(2023, 2, 7), new ArrayList<>(List.of("CSC100", "CSC330")));
        Faculty faculty2 = new Faculty("James Carter", "123 Oak Ave", "555-1234", "james.carter@univ.edu", "Office 102", 52000, LocalDate.of(2022, 9, 15), new ArrayList<>(List.of("CSC335", "CSC330", "CSC200", "CSC100")));
        Faculty faculty3 = new Faculty("Emily Reed", "789 Maple Dr", "555-8765", "emily.reed@univ.edu", "Office 103", 51000, LocalDate.of(2023, 1, 10), new ArrayList<>(List.of("CSC330", "CSC335", "CSC340")));
        Faculty faculty4 = new Faculty("Robert Hill", "321 Pine Ln", "555-4321", "robert.hill@univ.edu", "Office 104", 53000, LocalDate.of(2021, 6, 1), new ArrayList<>(List.of("CSC100", "CSC340")));
        Faculty faculty5 = new Faculty("Olivia Stone", "654 Birch Rd", "555-2222", "olivia.stone@univ.edu", "Office 105", 49500, LocalDate.of(2022, 11, 3), new ArrayList<>(List.of("CSC200", "CSC330", "CSC335", "CSC340", "CSC325")));
        Faculty faculty6 = new Faculty("Daniel Moore", "987 Cedar Blvd", "555-3344", "daniel.moore@univ.edu", "Office 106", 54000, LocalDate.of(2020, 8, 25), new ArrayList<>(List.of("CSC330", "CSC325", "CSC335")));

        Staff staff1 = new Staff("Taylor Brooks", "567 Elm St", "555-5678", "taylor.brooks@univ.edu", "Office 103", 50000, LocalDate.of(2023, 3, 15), "Registrar");
        Staff staff2 = new Staff("Morgan Ellis", "890 Pine Ave", "555-9012", "morgan.ellis@univ.edu", "Office 104", 51000, LocalDate.of(2022, 10, 5), "Education Coordinator");
        Staff staff3 = new Staff("Jordan Lane", "321 Oak Dr", "555-3456", "jordan.lane@univ.edu", "Office 105", 49500, LocalDate.of(2021, 7, 20), "Program Manager");
        Staff staff4 = new Staff();

        List<Employee> employees = new ArrayList<>();
        employees.add(faculty1);
        employees.add(faculty2);
        employees.add(faculty3);
        employees.add(faculty4);
        employees.add(faculty5);
        employees.add(faculty6);

        employees.add(staff1);
        employees.add(staff2);
        employees.add(staff3);
        employees.add(staff4);

        System.out.println("\nTest employees");
        for (Employee e : employees) {
            System.out.println(e);
        }

        //Print courses
        Student student1 = new Student("Liam Gray", "101 Maple St", "555-0001", "liam.gray@univ.edu", "freshman");
        Student student2 = new Student("Emma Scott", "102 Oak Ave", "555-0002", "emma.scott@univ.edu", "sophomore");
        Student student3 = new Student("Noah Reed", "103 Pine Blvd", "555-0003", "noah.reed@univ.edu", "junior");
        Student student4 = new Student("Ava Hughes", "104 Birch Rd", "555-0004", "ava.hughes@univ.edu", "senior");
        Student student5 = new Student("Ethan Bell", "105 Elm Dr", "555-0005", "ethan.bell@univ.edu", "freshman");
        Student student6 = new Student("Mia Ross", "106 Cedar Ln", "555-0006", "mia.ross@univ.edu", "sophomore");

        student1.addCourse("CSC100");
        student1.addCourse("CSC200");
        student1.addCourse("CSC330");

        student2.addCourse("CSC200");
        student2.addCourse("CSC330");
        student2.addCourse("CSC340");

        student3.addCourse("CSC330");
        student3.addCourse("CSC340");
        student3.addCourse("CSC325");

        student4.addCourse("CSC340");
        student4.addCourse("CSC325");
        student4.addCourse("CSC335");

        student5.addCourse("CSC325");
        student5.addCourse("CSC335");
        student5.addCourse("CSC100");

        student6.addCourse("CSC335");
        student6.addCourse("CSC100");
        student6.addCourse("CSC200");
        student6.addCourse("CSC340");
        student6.addCourse("CSC999");
        student6.removeCourse("CSC340");

        List<Student> students = List.of(student1, student2, student3, student4, student5, student6);

        //create list of faculty and set them only 1 course
        faculty1.setCourses(new ArrayList<>(List.of("CSC100")));
        faculty2.setCourses(new ArrayList<>(List.of("CSC200")));
        faculty3.setCourses(new ArrayList<>(List.of("CSC330")));
        faculty4.setCourses(new ArrayList<>(List.of("CSC340")));
        faculty5.setCourses(new ArrayList<>(List.of("CSC325")));
        faculty6.setCourses(new ArrayList<>(List.of("CSC335")));
        List<Faculty> faculties = List.of(faculty1, faculty2, faculty3, faculty4, faculty5, faculty6);

        //create list of staffs and set them all the courses
        staff1.setCourses(Course.ALLOWED_COURSES);
        staff2.setCourses(Course.ALLOWED_COURSES);
        staff3.setCourses(Course.ALLOWED_COURSES);
        staff4.setCourses(Course.ALLOWED_COURSES);
        List<Staff> staffs = List.of(staff1, staff2, staff3, staff4);


        System.out.println("\nPrint courses");
        for (String course : Course.ALLOWED_COURSES) {
            System.out.println("Course code: " + course);

            System.out.println("Students list:");
            for (Student student : students) {
                if (student.hasCourse(course)) {
                    System.out.println(student.getDetails());
                }
            }

            System.out.println("\nfaculty:");
            for (Faculty faculty : faculties) {
                if (faculty.hasCourse(course)) {
                    System.out.println(faculty.getDetails());
                    break;
                }
            }

            System.out.println("\nStaffs list:");
            for (Staff staff : staffs) {
                if (staff.hasCourse(course)) {
                    System.out.println(staff.getDetails());
                }
            }
        }
    }
}