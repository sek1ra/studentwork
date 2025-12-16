import java.time.LocalDate;

public class TestEmployee {
    public static void main(String[] args) {
        LocalDate ld = LocalDate.of(2024, 3, 8);
        Employee testEmployee = new Employee("Test Emp", "Emp Address", "555-3333", "emp@univ.edu", "Office 999", 99999, ld);
        System.out.println(testEmployee);
    }
}
