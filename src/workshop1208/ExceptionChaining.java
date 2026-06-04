package workshop1208;

public class ExceptionChaining {

    // Method that causes an original exception
    static void divide() throws ArithmeticException {
        int a = 10, b = 0;
        int result = a / b;   // Causes ArithmeticException
    }

    // Method that chains the exception
    static void process() throws Exception {
        try {
            divide();
        } catch (ArithmeticException e) {
            // Creating a new exception and chaining the original exception
            throw new Exception("Error occurred while processing division", e);
        }
    }

    public static void main(String[] args) {
        try {
            process();
        } catch (Exception e) {
            System.out.println("Main Exception: " + e.getMessage());
            System.out.println("Original Cause: " + e.getCause());
        }
    }
}
