import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
    public static void main(String[] args) {
        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");
        map.forEach((key, value) -> System.out.println(key + ": " + value));

        map.remove(1);
        System.out.println("¿Contiene la clave '1' después de eliminarla? " + map.containsKey(1));
    }
}