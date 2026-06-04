package workshop1117;

import java.util.Scanner;

public class Basiccal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter first number: ");
	    int num1 = sc.nextInt();
	    
	    System.out.print("Enter second number: ");
	    int num2 = sc.nextInt();
	    
	    int sum = num1 + num2;
        int difference = num1 - num2;
        int product = num1 * num2;
        if (num2 != 0) {
            double division = (double) num1 / num2;
            System.out.println("Division: " + division);
        } else {
            System.out.println("Division: Cannot divide by zero!");
        }

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);

        sc.close();
    }
}
