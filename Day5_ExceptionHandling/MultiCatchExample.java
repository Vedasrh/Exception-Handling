// TASK-2: Multiple Catch Blocks
// Handles multiple different exceptions

public class MultiCatchExample {
    public static void main(String[] args) {

        // Scenario 1: ArrayIndexOutOfBoundsException
        try {
            int arr[] = new int[5];
            arr[6] = 10;               // triggers ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        }

        // Scenario 2: ArithmeticException
        try {
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error: " + e.getMessage());
        }

        System.out.println("Program continues after multiple exception handling.");
    }
}
