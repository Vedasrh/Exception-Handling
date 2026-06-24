// TASK-6: Custom Exception
// Custom exception class for invalid salary validation

class InvalidSalaryException extends Exception {

    public InvalidSalaryException(String msg) {
        super(msg);
    }
}

public class CustomExceptionExample {

    static void checkSalary(double salary) throws InvalidSalaryException {
        if (salary < 10000) {
            throw new InvalidSalaryException("Salary too low: ₹" + salary + " is below minimum ₹10,000");
        } else {
            System.out.println("Valid salary: ₹" + salary);
        }
    }

    public static void main(String[] args) {

        // Test with invalid salary
        System.out.println("--- Test 1: Invalid Salary ---");
        try {
            checkSalary(5000);
        } catch (InvalidSalaryException e) {
            System.out.println("Custom Exception caught: " + e.getMessage());
        }

        // Test with valid salary
        System.out.println("\n--- Test 2: Valid Salary ---");
        try {
            checkSalary(25000);
        } catch (InvalidSalaryException e) {
            System.out.println("Custom Exception caught: " + e.getMessage());
        }
    }
}
