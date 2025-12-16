import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestFaculty {
    public static void main(String[] args) {
        LocalDate ld = LocalDate.of(2024, 3, 8);
        Faculty testFaculty = new Faculty("Test Faculty", "Faculty Address", "555-4444", "faculty@univ.edu", "Office 888", 88888, ld, new ArrayList<>(List.of("CSC100")));
        System.out.println(testFaculty);
    }
}