import java.io.File;
import java.io.FileNotFoundException;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
//URK23CS1274
public class FileWordCount {
    public static void main(String[] args) {
        Scanner userInputScanner = new Scanner(System.in);
        
        System.out.print("Enter the name or path of the input file (e.g., inputFile.txt): ");
        String inputFilePath = userInputScanner.nextLine();

        Map<String, Integer> wordCountMap = new TreeMap<>();

        try (Scanner fileScanner = new Scanner(new File(inputFilePath))) {
            while (fileScanner.hasNext()) {
                String word = fileScanner.next();

                wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: The file '" + inputFilePath + "' was not found.");
            System.out.println("Please make sure the file name is correct and located in your project root.");
            userInputScanner.close();
            return;
        }

        System.out.println("\n--- Console Output ---");
        for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        userInputScanner.close();
    }
}