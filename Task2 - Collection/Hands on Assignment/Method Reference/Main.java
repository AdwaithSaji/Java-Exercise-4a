//URK23CS1274
interface FactorialFunction {
    int calculate(int n);
}
class MathOperations {
    int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        int fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}
public class Main {
    public static void main(String[] args) {
        final MathOperations mathOps = new MathOperations();
        
        FactorialFunction factorialRef = new FactorialFunction() {
            public int calculate(int n) {
                return mathOps.factorial(n);
            }
        }; 
        int number = 5;
        int result = factorialRef.calculate(number);        
        System.out.println(result);
    }
}