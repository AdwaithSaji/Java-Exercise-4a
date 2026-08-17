import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
//URK23CS1274
public class CharacterCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the file name");
        String fileName = scanner.nextLine();
        System.out.println("Enter the character to be counted");
        String charInput = scanner.nextLine();
       
        if (charInput.isEmpty()) {
            System.out.println("No character entered.");
            scanner.close();
            return;
        }        
        char charToCount = charInput.charAt(0);
        char targetChar = Character.toLowerCase(charToCount);
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            int c;
            while ((c = reader.read()) != -1) {
                if (Character.toLowerCase((char) c) == targetChar) {
                    count++;
                }
            }

            System.out.printf("File '%s' has %d instances of letter '%c'.%n", fileName, count, charToCount);
            
        } catch (IOException e) {
            System.out.println("Error: The file '" + fileName + "' could not be found or read.");
        } finally {
            scanner.close();
        }
    }
}