package workshop1208;
public class Nestedtrycatch {

    public static void main(String[] args) {

        try {
            // Outer try block
            int[] numbers = {10, 20, 30};

            try {
                // Inner try block
                int result = numbers[5] / 0;
                System.out.println(result);

            } catch (ArithmeticException e) {
                // Inner catch block
                System.out.println("Inner catch: Cannot divide by zero");
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            // Outer catch block
            System.out.println("Outer catch: Array index is out of bounds");
        }

        System.out.println("Program continues normally...");
    }
}

