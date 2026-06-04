package workshop1208;

import java.util.Scanner;

public class UserInputExceptionHandling {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int number = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Enter an integer: ");
                number = sc.nextInt();  // may throw InputMismatchException
                validInput = true;      // input is valid, exit loop
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter an integer.");
                sc.nextLine();  // clear the invalid input
            }
        }

        System.out.println("You entered: " + number);
        sc.close();
    }
}
