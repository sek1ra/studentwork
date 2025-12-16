import java.time.LocalDate;

class Employee extends Person {
    private String office;
    private double salary;
    private LocalDate dateHired;

    public Employee(String n, String a, String pn, String ea, String of, double s, LocalDate dh) {
        super(n, a, pn, ea);
        office = of;
        salary = s;
        dateHired = dh;
    }

    public String getOffice() {
        return office;
    }

    public void setOffice(String of) {
        office = of;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double s) {
        salary = s;
    }

    public LocalDate getDateHired() {
        return dateHired;
    }

    public void setDateHired(LocalDate dh) {
        dateHired = dh;
    }

    public String getDetails() {
        String resultString = super.getDetails();
        resultString += "Office: " + office + "\n";
        resultString += "Salary: " + salary + "\n";
        resultString += "DateHired: " + dateHired + "\n";

        return resultString;
    }
}