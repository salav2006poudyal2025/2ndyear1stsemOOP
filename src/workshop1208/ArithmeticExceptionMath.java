package workshop1208;

public class ArithmeticExceptionMath {

 public static void main(String[] args) {


     try {
         int a = 20;
         int b = 0;

         int result = a / b;

         System.out.println("Result: " + result);
     } 
     catch (ArithmeticException e) {
         System.out.println("ArithmeticException caught: " + e.getMessage());
     }

     System.out.println("Program continues after handling the exception.");
 }
}
