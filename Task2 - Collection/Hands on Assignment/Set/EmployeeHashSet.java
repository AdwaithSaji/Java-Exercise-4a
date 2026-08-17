import java.util.HashSet;
import java.util.Iterator;
//URK23CS1274
public class EmployeeHashSet {
    public static void main(String[] args) {
        HashSet<String> employees = new HashSet<>();
        employees.add("Alice");
        employees.add("Bob");
        employees.add("Charlie");
        employees.add("Diana");

        Iterator<String> iterator = employees.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}