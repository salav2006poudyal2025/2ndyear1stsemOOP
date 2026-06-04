package workshop1208;

public class Finally {

    public static void main(String[] args) {

        try {
            int a = 10 / 0;   // causes exception
            System.out.println(a);

        } catch (ArithmeticException e) {
            System.out.println("Exception caught");

        } finally {
            // This block always executes
            System.out.println("Finally block executed");
        }
    }
}
