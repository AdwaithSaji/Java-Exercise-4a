import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
//URK23CS1274
public class HashMapStringExample {
    public static void main(String[] args) {
        HashMap<String, String> capitalMap = new HashMap<>();

        capitalMap.put("USA", "Washington, D.C.");
        capitalMap.put("France", "Paris");
        capitalMap.put("Japan", "Tokyo");
        capitalMap.put("India", "New Delhi");

        System.out.println("--- Initial Map Contents ---");
        System.out.println(capitalMap);
        System.out.println();

        String searchKey = "Japan";
        if (capitalMap.containsKey(searchKey)) {
            System.out.println("a) Key Check: The key **'" + searchKey + "'** exists in the map.");
        } else {
            System.out.println("a) Key Check: The key **'" + searchKey + "'** does not exist in the map.");
        }

        String searchValue = "Paris";
        if (capitalMap.containsValue(searchValue)) {
            System.out.println("b) Value Check: The value **'" + searchValue + "'** exists in the map.");
        } else {
            System.out.println("b) Value Check: The value **'" + searchValue + "'** does not exist in the map.");
        }

        System.out.println();

        System.out.println("c) Iterating through the map using an Iterator:");
        Iterator<Map.Entry<String, String>> iterator = capitalMap.entrySet().iterator();
        
        while (iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            System.out.println("   Key: " + entry.getKey() + " => Value: " + entry.getValue());
        }
    }
}