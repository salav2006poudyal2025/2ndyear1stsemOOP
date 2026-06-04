package workshop1208;

public class MultipleExceptionHandling {

    public static void main(String[] args) {

        try {
            // ArithmeticException: divide by zero
//            int result = 10 / 0;

            // ArrayIndexOutOfBoundsException: invalid index access
            int[] nums = {1, 2, 3};
            System.out.println(nums[5]);

            // NullPointerException: calling method on null reference
            String text = null;
            System.out.println(text.length());

        } 
        catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
        catch (Exception e) {  
            System.out.println("Caught General Exception: " + e.getMessage());
        }

        System.out.println("Program continues normally...");
    }
}
