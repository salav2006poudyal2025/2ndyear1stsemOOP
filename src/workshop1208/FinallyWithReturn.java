package workshop1208;

public class FinallyWithReturn {

    static int test() {

        try {
            System.out.println("Inside try block");
            return 10;   // return from try

        } catch (Exception e) {
            return 20;   // return from catch

        } finally {
            System.out.println("Finally block executed");
        }
    }

    public static void main(String[] args) {
        int result = test();
        System.out.println("Returned value: " + result);
    }
}
