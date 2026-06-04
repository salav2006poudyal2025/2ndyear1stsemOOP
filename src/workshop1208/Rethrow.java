package workshop1208;

public class Rethrow {

    static void test() throws Exception {
        try {
            int a = 10 / 0;  // causes ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in test: " + e);
            throw e;  // rethrowing the exception
        }
    }

    public static void main(String[] args) {
        try {
            test();
        } catch (Exception e) {
            System.out.println("Exception handled in main: " + e);
        }

        System.out.println("Program continues normally...");
    }
}
