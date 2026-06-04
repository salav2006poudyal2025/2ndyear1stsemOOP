package workshop1208;
//Custom checked exception (must extend Exception)
class MyCheckedException extends Exception {
 MyCheckedException(String message) {
     super(message);
 }
}
public class CheckedUnchecked {
	
 // Method demonstrating checked exception
 static void checkAge(int age) throws MyCheckedException {
     if (age < 18) {
         throw new MyCheckedException("Age must be 18 or above!");
     } else {
         System.out.println("Age is valid: " + age);
     }
 }

 // Method demonstrating unchecked exception
 static void divide(int a, int b) {
     int result = a / b;  // ArithmeticException (unchecked)
     System.out.println("Result: " + result);
 }

 public static void main(String[] args) {

     // Handling checked exception
     try {
         checkAge(15);  // This will throw custom checked exception
     } catch (MyCheckedException e) {
         System.out.println("Checked Exception caught: " + e.getMessage());
     }

     // Handling unchecked exception
     try {
         divide(10, 0);  // This will throw ArithmeticException
     } catch (ArithmeticException e) {
         System.out.println("Unchecked Exception caught: " + e);
     }

     System.out.println("Program continues...");
 }
}
