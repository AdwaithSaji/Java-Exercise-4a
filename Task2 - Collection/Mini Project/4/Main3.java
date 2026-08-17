import java.util.*;
//URK23CS1274
class Card1 {
    private String symbol;
    private int number;

    public Card1(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }

    public String getSymbol() {
        return symbol;
    }

    public int getNumber() {
        return number;
    }
}

public class Main3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Number of Cards :");
        int n = sc.nextInt();
        
        Map<String, List<Card1>> cardMap = new TreeMap<String, List<Card1>>();
        
        for (int i = 1; i <= n; i++) {
            System.out.println("Enter card " + i + ":");
            String symbol = sc.next();
            int number = sc.nextInt();
            
            Card1 card1 = new Card1(symbol, number);
            
            if (!cardMap.containsKey(symbol)) {
                cardMap.put(symbol, new ArrayList<Card1>());
            }
            
            cardMap.get(symbol).add(card1);
        }
        
        System.out.println("Distinct Symbols are :");
        StringBuilder sb = new StringBuilder();
        for (String symbol : cardMap.keySet()) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(symbol);
        }
        System.out.println(sb.toString());
        
        for (Map.Entry<String, List<Card1>> entry : cardMap.entrySet()) {
            String symbol = entry.getKey();
            List<Card1> cards = entry.getValue();
            
            System.out.println("Cards in " + symbol + " Symbol");
            int sum = 0;
            
            for (Card1 card1 : cards) {
                System.out.println(card1.getSymbol() + " " + card1.getNumber());
                sum += card1.getNumber();
            }
            
            System.out.println("Number of cards : " + cards.size());
            System.out.println("Sum of Numbers : " + sum);
        }
        
        sc.close();
    }
}