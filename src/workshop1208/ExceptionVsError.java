package workshop1208;
public class ExceptionVsError {

    // Method to demonstrate Exception
    static void exceptionExample() {
        try {
            int a = 10;
            int b = 0;
            int result = a / b;  // Causes ArithmeticException
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e);
        }
    }

    // Method to demonstrate Error
    static void errorExample() {
        errorExample(); // Infinite recursive call → StackOverflowError
    }

    public static void main(String[] args) {

        System.out.println("Demonstrating Exception:");
        exceptionExample();

        System.out.println("\nDemonstrating Error:");
        try {
            errorExample();
        } catch (StackOverflowError e) {
            System.out.println("Error caught: " + e);
        }
    }
}
