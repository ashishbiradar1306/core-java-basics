package collection.linkedhashmap;
import java.util.LinkedHashMap;

public class LinkedHashMap1 {
    public static void main(String[] args) {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        System.out.println("Checking size before adding an element :"+linkedHashMap.size());
        System.out.println("Is linkedHashMap is empty :"+linkedHashMap.isEmpty());

        // Adding an elements into map
        linkedHashMap.put("Ashish",101);
        linkedHashMap.put("Akshay",102);
        linkedHashMap.put("Nitin",103);
        linkedHashMap.put("Nikhil",104);
        System.out.println(linkedHashMap);

        linkedHashMap.put(null,null);
        System.out.println("Checking size after adding an element :"+linkedHashMap.size());
    }
}