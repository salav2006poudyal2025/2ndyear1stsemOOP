package workshop1208;

public class MultipleCatch {

    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 0;

            // This may cause ArithmeticException
//            int result = a / b;

            // This may cause ArrayIndexOutOfBoundsException
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);

            // This may cause NullPointerException
            String str = null;
            System.out.println(str.length());

        } 
        catch (ArithmeticException e) {
            System.out.println("Arithmetic Error: Division by zero is not allowed.");
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Error: Index out of range.");
        } 
        catch (NullPointerException e) {
            System.out.println("Null Error: Trying to access a null object.");
        } 
        catch (Exception e) {
            System.out.println("General Error: " + e.getMessage());
        }

        System.out.println("Program continues...");
    }
}