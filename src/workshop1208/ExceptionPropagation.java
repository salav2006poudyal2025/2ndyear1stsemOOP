package workshop1208;

public class ExceptionPropagation {

    // Method 1: declares that it throws ArithmeticException
    static void divide() throws ArithmeticException {
        int a = 10 / 0;  // causes exception
    }

    // Method 2: calls divide() and declares throws
    static void calculate() throws ArithmeticException {
        divide();  // exception propagates here
    }

    public static void main(String[] args) {

        try {
            calculate();  // exception propagates to main
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in main: " + e);
        }

        System.out.println("Program continues normally...");
    }
}
