// TASK-3: Finally Block
// finally block always executes regardless of exception

public class FinallyExample {
    public static void main(String[] args) {

        // Scenario 1: No exception - finally still runs
        System.out.println("--- Scenario 1: No Exception ---");
        try {
            int data = 10 / 2;
            System.out.println("Result: " + data);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }

        // Scenario 2: Exception occurs - finally still runs
        System.out.println("\n--- Scenario 2: With Exception ---");
        try {
            int data = 10 / 0;
            System.out.println("Result: " + data);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
}
