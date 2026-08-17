import java.util.ArrayList;
import java.util.Arrays;
//URK23CS1274
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(12, 16, 25, 8, 9, 0, -4, 49, 10, 64));
        
        ArrayList<Integer> perfectSquares = new ArrayList<>();
        
        for (int num : numbers) {
            if (num >= 0) {
                int root = (int) Math.sqrt(num);
                if (root * root == num) {
                    perfectSquares.add(num);
                }
            }
        }
        
        System.out.println(perfectSquares);
    }
}