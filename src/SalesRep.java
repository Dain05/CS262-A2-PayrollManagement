// Assignment #2 – Payroll Management
// Course: CS262 – Introduction to Object-Oriented Programming II
// Lecturer: Doron Williams
// Name: Dain Thorpe ID: 2301011605
// Name: Joan Johnson-Brown ID: 2401010520
// Name: Shanique Wisdom ID: 2401010649
// Name: Pasha Pinnock ID: 2401011323
// Name: Dante Graham ID: 2401010192

public class SalesRep extends StaffMember {

    private double allowance;

    public SalesRep(String name, int id, int hoursWorked, double allowance) {
        super(name, id, hoursWorked);
        this.allowance = allowance;
    }

    @Override
    public void display() {
        super.display();
        System.out.printf("Allowance: $%.2f\n", allowance);
    }

    @Override
    public double calculateSalary() {
        return (hoursWorked * 1500) + allowance;
    }
}