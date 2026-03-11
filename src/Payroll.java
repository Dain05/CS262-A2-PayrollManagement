// Assignment #2 – Payroll Management
// Course: CS262 – Introduction to Object-Oriented Programming II
// Lecturer: Doron Williams
// Name: Dain Thorpe ID: 2301011605
// Name: Joan Johnson-Brown ID: 2401010520
// Name: Shanique Wisdom ID: 2401010649
// Name: Pasha Pinnock ID: 2401011323
// Name: Dante Graham ID: 2401010192

import java.io.PrintWriter;
import java.util.ArrayList;

public class Payroll {

    public static void main(String[] args) {

        Manager manager = new Manager("Shanique Wisdom", 201, 40, 15000);

        System.out.println("===== Manager Details =====");
        manager.display();
        System.out.printf("Salary: $%.2f\n", manager.calculateSalary());
        System.out.println();

        ArrayList<SalesRep> salesReps = new ArrayList<>();

        salesReps.add(new SalesRep("Dain Thorpe", 301, 40, 5000));
        salesReps.add(new SalesRep("Joan Johnson-Brown", 302, 38, 4500));
        salesReps.add(new SalesRep("Pasha Pinnock", 303, 42, 5500));
        salesReps.add(new SalesRep("Dante Graham", 304, 40, 4000));
        salesReps.add(new SalesRep("Shanique Wisdom", 305, 36, 3000));

        System.out.println("===== Sales Representatives =====");

        for (SalesRep rep : salesReps) {
            rep.display();
            System.out.printf("Salary: $%.2f\n", rep.calculateSalary());
            System.out.println();
        }

        try (PrintWriter writer = new PrintWriter("Paystubs.txt")) {

            writer.println("===== PAYSTUBS =====");
            writer.println("Manager:");
            writer.printf("%s | ID: %d | Salary: $%.2f%n",
                    manager.name, manager.id, manager.calculateSalary());
            writer.println();

            writer.println("Sales Representatives:");
            for (SalesRep rep : salesReps) {
                writer.printf("%s | ID: %d | Salary: $%.2f%n",
                        rep.name, rep.id, rep.calculateSalary());
            }

            System.out.println("Paystubs.txt created successfully.");

        } catch (Exception e) {
            System.out.println("Error writing file.");
        }
    }
}