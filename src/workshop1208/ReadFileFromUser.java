package workshop1208;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFileFromUser {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Scanner fileReader = null;

        try {
            // Ask user for filename
            System.out.print("Enter file name: ");
            String fileName = input.nextLine();

            File file = new File(fileName);
            fileReader = new Scanner(file);

            // Read file content
            System.out.println("\nFile contents:");
            while (fileReader.hasNextLine()) {
                System.out.println(fileReader.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
            System.out.println("Please check the file name or path.");

        } finally {
            // Close resources
            if (fileReader != null) {
                fileReader.close();
            }
            input.close();
        }
    }
}
