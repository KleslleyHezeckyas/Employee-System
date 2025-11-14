package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Locale;
import entities.Employee;

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        List<Employee> employees = new ArrayList<>();

        int option;

        do {
            System.out.println("\n=== EMPLOYEE MANAGEMENT SYSTEM ===");
            System.out.println("1 - Add employee");
            System.out.println("2 - List all employees");
            System.out.println("3 - Update employee salary");
            System.out.println("4 - Remove employee");
            System.out.println("5 - Show total payroll");
            System.out.println("0 - Exit");
            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {

                case 1:
                    System.out.print("Enter employee name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter employee position: ");
                    String position = sc.nextLine();

                    System.out.print("Enter employee salary: $");
                    double salary = sc.nextDouble();

                    employees.add(new Employee(name, position, salary));
                    System.out.println("Employee added successfully!");
                    break;

                case 2:
                    if (employees.isEmpty()) {
                        System.out.println("No employees registered yet.");
                    } else {
                        System.out.println("\n--- LIST OF EMPLOYEES ---");
                        for (int i = 0; i < employees.size(); i++) {
                            System.out.println((i + 1) + ". " + employees.get(i));
                        }
                    }
                    break;

                case 3:
                    if (employees.isEmpty()) {
                        System.out.println("No employees to update.");
                    } else {
                        System.out.println("\n--- SELECT EMPLOYEE TO UPDATE ---");
                        for (int i = 0; i < employees.size(); i++) {
                            System.out.println((i + 1) + ". " + employees.get(i).getName());
                        }
                        System.out.print("Enter the number of the employee: ");
                        int index = sc.nextInt();

                        if (index > 0 && index <= employees.size()) {
                            System.out.print("Enter new salary: $");
                            double newSalary = sc.nextDouble();
                            employees.get(index - 1).setSalary(newSalary);
                            System.out.println("Salary updated successfully!");
                        } else {
                            System.out.println("Invalid employee number.");
                        }
                    }
                    break;

                case 4:
                    if (employees.isEmpty()) {
                        System.out.println("No employees to remove.");
                    } else {
                        System.out.println("\n--- SELECT EMPLOYEE TO REMOVE ---");
                        for (int i = 0; i < employees.size(); i++) {
                            System.out.println((i + 1) + ". " + employees.get(i).getName());
                        }
                        System.out.print("Enter the number of the employee to remove: ");
                        int removeIndex = sc.nextInt();

                        if (removeIndex > 0 && removeIndex <= employees.size()) {
                            employees.remove(removeIndex - 1);
                            System.out.println("Employee removed successfully!");
                        } else {
                            System.out.println("Invalid employee number.");
                        }
                    }
                    break;

                case 5:
                    double totalPayroll = 0;
                    for (Employee e : employees) {
                        totalPayroll += e.getSalary();
                    }
                    System.out.printf("Total payroll: $%.2f%n", totalPayroll);
                    break;

                case 0:
                    System.out.println("Exiting the system...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }

        } while (option != 0);

        sc.close();
    }
}
