import java.util.ArrayList;
import java.util.Random;
//URK23CS1274
public class Main {

    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<Integer>();
        Random random = new Random();

        for (int i = 0; i < 25; i++) {
            al.add(random.nextInt(100) + 1);
        }

        for (Integer n : al) {
            if (isPrime(n)) {
                System.out.println(n);
            }
        }
    }
}