// TASK-1: Basic Try-Catch
// Handles division by zero exception

public class ExceptionExample {
    public static void main(String[] args) {

        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Program continues after exception handling.");
    }
}