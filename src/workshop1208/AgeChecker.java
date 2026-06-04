package workshop1208;

import java.util.Scanner;

//Custom checked exception
class InvalidAgeException extends Exception {
 InvalidAgeException(String message) {
     super(message);
 }
}

public class AgeChecker {

 // Method to check age
 static void checkAge(int age) throws InvalidAgeException {
     if (age < 18) {
         throw new InvalidAgeException("Age is below 18. Not allowed!");
     } else {
         System.out.println("Age is valid: " + age);
     }
 }

 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     System.out.print("Enter your age: ");
     int age = sc.nextInt();

     try {
         checkAge(age);  // Check the age
     } catch (InvalidAgeException e) {
         System.out.println("Exception caught: " + e.getMessage());
     }

     System.out.println("Program continues...");
     sc.close();
 }
}
