package workshop1208;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FinallyResource {

    public static void main(String[] args) {

        BufferedReader reader = null;

        try {
            // Open a file (make sure sample.txt exists)
            reader = new BufferedReader(new FileReader("sample.txt"));

            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());

        } finally {
            // Closing the resource in finally block
            try {
                if (reader != null) {
                    reader.close();
                    System.out.println("File closed successfully.");
                }
            } catch (IOException e) {
                System.out.println("Error closing file.");
            }
        }
    }
}
