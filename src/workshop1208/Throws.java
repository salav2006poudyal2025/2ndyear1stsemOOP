package workshop1208;

public class Throws {

    // Method that declares exception using throws
    static void divide(int a, int b) throws ArithmeticException {
        int result = a / b;
        System.out.println("Result: " + result);
    }

    public static void main(String[] args) {

        try {
            // Calling method
            divide(10, 0);

        } catch (ArithmeticException e) {
            // Handling exception here
            System.out.println("Exception caught in main: Division by zero");
        }
        }
}
