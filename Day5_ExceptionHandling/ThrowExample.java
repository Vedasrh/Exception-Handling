// TASK-4: Throw Keyword
// Manually throws an exception based on a custom condition

public class ThrowExample {
    public static void main(String[] args) {

        int age = 15;

        try {
            if (age < 18) {
                throw new ArithmeticException("Not eligible to vote");
            } else {
                System.out.println("Eligible to vote");
            }
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues after throw handling.");
    }
}
