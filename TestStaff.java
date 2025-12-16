import java.time.LocalDate;

public class TestStaff {
    public static void main(String[] args) {
        LocalDate ld = LocalDate.of(2024, 3, 8);
        Staff testStaff = new Staff("Test Staff", "Staff Address", "555-5555", "staff@univ.edu", "Office 777", 77777, ld, "Registrar");
        System.out.println(testStaff);

        Staff testStaff2 = new Staff();
        System.out.println(testStaff2);
        System.out.println(testStaff2.getTitle());
    }
}
