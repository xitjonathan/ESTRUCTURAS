import java.util.Hashtable;

public class HashTableExample {
    public static void main(String[] args) {
        Hashtable<Integer, String> table = new Hashtable<>();
        table.put(1, "A");
        table.put(2, "B");
        table.put(3, "C");
        for (Integer key : table.keySet()) {
            System.out.println(key + ": " + table.get(key));
        }
    }
}
