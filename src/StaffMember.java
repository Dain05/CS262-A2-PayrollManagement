// Assignment #2 – Payroll Management
// Course: CS262 – Introduction to Object-Oriented Programming II
// Lecturer: Doron Williams
// Name: Dain Thorpe ID: 2301011605
// Name: Joan Johnson-Brown ID: 2401010520
// Name: Shanique Wisdom ID: 2401010649
// Name: Pasha Pinnock ID: 2401011323
// Name: Dante Graham ID: 2401010192

public abstract class StaffMember {

    protected String name;
    protected int id;
    protected int hoursWorked;

    public StaffMember(String name, int id, int hoursWorked) {
        this.name = name;
        this.id = id;
        this.hoursWorked = hoursWorked;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Hours Worked: " + hoursWorked);
    }

    public abstract double calculateSalary();
}