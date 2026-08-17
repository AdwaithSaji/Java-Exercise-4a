import java.util.ArrayList;
import java.util.Arrays;
//URK23CS1274
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(Arrays.asList(10, -4, 7, -3, -8, 0, -2, 5, -12));
        
        ArrayList<Integer> negativeEvens = new ArrayList<>();
        
        for (int num : numbers) {
            if (num < 0 && num % 2 == 0) {
                negativeEvens.add(num);
            }
        }
        
        System.out.println(negativeEvens);
    }
}