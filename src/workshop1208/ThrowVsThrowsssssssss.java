package workshop1208;

public class ThrowVsThrowsssssssss {

    // Method using 'throws'
    static void checkAge(int age) throws ArithmeticException {
        if (age < 18) {
            // Using 'throw' to explicitly throw an exception
            throw new ArithmeticException("Age must be 18 or above.");
        }
        System.out.println("Age is valid.");
    }

    // Method declaring exception using 'throws'
    static void divide(int a, int b) throws ArithmeticException {
        int result = a / b;   // May throw ArithmeticException
        System.out.println("Result = " + result);
    }

    public static void main(String[] args) {

        try {
            // Calling methods
            checkAge(16);      // Causes exception
            divide(10, 0);     // Causes exception

        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        }

        System.out.println("Program continues normally.");
    }
}
