package workshop1208;

import java.util.Scanner;

public class ExceptionHandlingReliability {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            // Taking user input
            System.out.print("Enter first number: ");
            int a = sc.nextInt();

            System.out.print("Enter second number: ");
            int b = sc.nextInt();

            // Risky operation
            int result = a / b;

            System.out.println("Result = " + result);

        } catch (ArithmeticException e) {
            // Handles divide-by-zero error
            System.out.println("Error: Cannot divide by zero.");

        } catch (Exception e) {
            // Handles invalid input or other errors
            System.out.println("Invalid input. Please enter numbers only.");

        } finally {
            // Always executed
            System.out.println("Program continues safely.");
            sc.close();
        }

        // Program does not terminate abnormally
        System.out.println("End of program.");
    }
}
