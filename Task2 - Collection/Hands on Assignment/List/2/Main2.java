import java.util.ArrayList;
import java.util.Iterator;
//URK23CS1274
public class Main2 {    
    public static void printAll(ArrayList<String> list) {
        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();        
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Mango");
        fruits.add("Orange");        
        printAll(fruits);
    }
}