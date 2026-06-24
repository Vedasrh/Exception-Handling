// TASK-5: Throws Keyword
// Method declares exception using throws; caller handles it

class ThrowsTest {

    // Method declares it may throw ArithmeticException
    static void check() throws ArithmeticException {
    }

    public static void main(String[] args) {
        try {
            check();
        } catch (Exception e) {
            System.out.println("Handled exception: " + e.getMessage());
        }

        System.out.println("Program continues after throws handling.");
    }
}
