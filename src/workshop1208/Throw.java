package workshop1208;

import java.util.Scanner;

public class Throw {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        // Manually throwing exception for invalid input
        if (age < 0) {
            throw new ArithmeticException("Invalid age entered");
        }

        System.out.println("Your age is: " + age);
        sc.close();
    }
}

