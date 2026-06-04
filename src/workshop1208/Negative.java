package workshop1208;

import java.util.Scanner;

class NegativeNumberException extends Exception {
 public NegativeNumberException(String msg) {
     super(msg);
 }
}

public class Negative {
 public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     try {
         System.out.print("Enter a number: ");
         int num = sc.nextInt();

         if (num < 0) {
             throw new NegativeNumberException("Number cannot be negative!");
         }

         System.out.println("You entered: " + num);

     } catch (NegativeNumberException e) {
         System.out.println(e.getMessage());
     }

     sc.close();
 }
}

