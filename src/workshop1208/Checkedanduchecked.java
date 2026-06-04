package workshop1208;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Checkedanduchecked {

    public static void main(String[] args) {

        // 1. ArithmeticException (divide by zero)
        try {
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Caught Unchecked Exception: ArithmeticException -> " + e.getMessage());
        }

        // 2. ArrayIndexOutOfBoundsException
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught Unchecked Exception: ArrayIndexOutOfBoundsException -> " + e.getMessage());
        }

        // 3. NullPointerException
        try {
            String s = null;
            System.out.println(s.length());
        } catch (NullPointerException e) {
            System.out.println("Caught Unchecked Exception: NullPointerException -> " + e.getMessage());
        }



        // FileNotFoundException (under IOException)
        try {
            FileReader file = new FileReader("non_existing_file.txt");
        } catch (IOException e) {
            System.out.println("Caught Checked Exception: IOException -> " + e.getMessage());
        }

        System.out.println("\nProgram Completed Successfully!");
    }
}
