package workshop1208;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class TryWithResources {

    public static void main(String[] args) {

        // try-with-resources
        try (BufferedReader br = new BufferedReader(new FileReader("test.txt"))) {

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}
