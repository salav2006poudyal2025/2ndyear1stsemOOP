package workshop1208;
/*
Throwable (root class for all errors/exceptions)
├── Error (Serious problems — NOT meant to be handled)
│     ├── OutOfMemoryError
│     ├── StackOverflowError
│     └── VirtualMachineError
│
└── Exception (Problems that CAN be handled)
      ├── RuntimeException (Unchecked Exceptions)
      │       ├── ArithmeticException
      │       ├── NullPointerException
      │       ├── ArrayIndexOutOfBoundsException
      │       ├── NumberFormatException
      │       ├── ClassCastException
      │       └── IllegalArgumentException
      │
      └── IOException (Checked Exceptions)
              ├── FileNotFoundException
              ├── EOFException
              └── SocketException

Checked Exception = must handle using try-catch or throws
Unchecked Exception = occurs at runtime, handling optional
*/

public class ExceptionHierarchyDemo {
public static void main(String[] args) {
    System.out.println("=== Demonstrating Runtime Exceptions ===");
    // 1. ArithmeticException Example (Divide by zero)
    try {
        int a = 10 / 0;
    } catch (ArithmeticException e) {
        System.out.println("ArithmeticException caught: " + e.getMessage());
    }
    // 2. NullPointerException Example
    try {
        String s = null;
        System.out.println(s.length());
    } catch (NullPointerException e) {
        System.out.println("NullPointerException caught: " + e.getMessage());
    }
    // 3. ArrayIndexOutOfBoundsException Example
    try {
        int[] arr = {1, 2, 3};
        System.out.println(arr[5]);
    } catch (ArrayIndexOutOfBoundsException e) {
        System.out.println("ArrayIndexOutOfBoundsException caught: " + e.getMessage());
    }
    System.out.println("\n=== Demonstrating Checked Exceptions ===");
    // 4. FileNotFoundException Example
    try {
        java.io.FileReader file = new java.io.FileReader("unknown.txt");
    } catch (java.io.FileNotFoundException e) {
        System.out.println("FileNotFoundException caught: " + e.getMessage());
    }
    System.out.println("\n=== Demonstrating Error (Not meant to handle) ===");
    // 5. Error Example (StackOverflowError)
    try {
        recursive();
    } catch (StackOverflowError e) {
        System.out.println("StackOverflowError caught (rare to handle): " + e);
    }
}
// Recursive function to cause StackOverflowError
static void recursive() {
    recursive();
}
}
