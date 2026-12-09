package collection.hashmap;
import java.util.HashMap;

public class HashMapEx1 {
    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        boolean empty = hashMap.isEmpty();
        System.out.println("Is hashmap empty :"+empty);
        hashMap.put(1, "Ashish");
        hashMap.put(2, "Aditya");
        hashMap.put(3, "Laxman");
        hashMap.put(4, "Aditya");
        hashMap.put(5, "Dhanaji");

        System.out.println(hashMap);
        System.out.println("Size of an hash map:"+hashMap.size());
        hashMap.put(null,null);
        System.out.println(hashMap);
    }
}
