package workshop1208;

public class MultiCatch {

    public static void main(String[] args) {

        try {
            int[] numbers = {1, 2, 3};
            
            // This will cause ArrayIndexOutOfBoundsException
            System.out.println(numbers[5]);
            
            // This will cause ArithmeticException
            int result = 10 / 0;
            
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception caught: " + e);
        }

        System.out.println("Program continues normally...");
    }
}
