import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;
//URK23CS1274
class Card implements Comparable<Card> {
    private String symbol;
    private int number;
    public Card(String symbol, int number) {
        this.symbol = symbol;
        this.number = number;
    }
    public String getSymbol() {
        return symbol;
    }
    public int getNumber() {
        return number;
    }
    @Override
    public int compareTo(Card other) {
        return this.symbol.compareTo(other.symbol);
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Card card = (Card) obj;
        return symbol.equals(card.symbol);
    }
    @Override
    public int hashCode() {
        return symbol.hashCode();
}}
public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Set<Card> cards = new TreeSet<>();
        int count = 0;
        while (cards.size() < 4) {
            System.out.println("Enter a card :");
            String symbol = sc.next();
            int number = sc.nextInt();          
            cards.add(new Card(symbol, number));
            count++;
        }
        System.out.println("Four symbols gathered in " + count + " cards.");
        System.out.println("Cards in Set are :");
        for (Card c : cards) {
            System.out.println(c.getSymbol() + " " + c.getNumber());
        }        
        sc.close();
}}
