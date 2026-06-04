package workshop1208;

import java.util.Scanner;

// Custom Exception 1
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

// Custom Exception 2
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class MultipleCustomExceptions {

    // Method to check age
    static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        }
    }

    // Method to check balance
    static void checkBalance(double balance) throws InsufficientBalanceException {
        if (balance < 1000) {
            throw new InsufficientBalanceException("Minimum balance must be 1000.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter account balance: ");
            double balance = sc.nextDouble();

            checkAge(age);
            checkBalance(balance);

            System.out.println("All conditions satisfied. Access granted.");

        } catch (InvalidAgeException e) {
            System.out.println("Age Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println("Balance Error: " + e.getMessage());

        } finally {
            sc.close();
            System.out.println("Program execution completed.");
        }
    }
}
