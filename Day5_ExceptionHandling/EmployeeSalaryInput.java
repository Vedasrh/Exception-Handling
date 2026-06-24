// TASK-7: Real-Time Scenario
// Employee salary input with validation and exception handling

import java.util.Scanner;

class InvalidEmployeeSalaryException extends Exception {
    public InvalidEmployeeSalaryException(String msg) {
        super(msg);
    }
}

public class EmployeeSalaryInput {

    static void validateSalary(double salary) throws InvalidEmployeeSalaryException {
        if (salary <= 0) {
            throw new InvalidEmployeeSalaryException("Salary must be greater than zero.");
        }
        if (salary < 10000) {
            throw new InvalidEmployeeSalaryException("Salary ₹" + salary + " is below minimum wage of ₹10,000.");
        }
        if (salary > 1000000) {
            throw new InvalidEmployeeSalaryException("Salary ₹" + salary + " exceeds allowed limit of ₹10,00,000.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("========== Employee Salary Validator ==========");
        System.out.print("Enter Employee Name : ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Salary: ₹");

        try {
            double salary = Double.parseDouble(scanner.nextLine());
            validateSalary(salary);
            System.out.println("\n✅ Employee   : " + name);
            System.out.println("   Salary     : ₹" + salary);
            System.out.println("   Status     : Salary is valid and recorded.");
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid input! Please enter a numeric salary value.");
        } catch (InvalidEmployeeSalaryException e) {
            System.out.println("❌ Validation Error: " + e.getMessage());
        } finally {
            System.out.println("\n[System] Salary validation process completed.");
            scanner.close();
        }
    }
}
