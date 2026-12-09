package collection.hashmap;

import java.util.HashMap;

public class AddingDuplicateKeys {
    public static void main(String[] args) {

        // When we insert a duplicate key into a Map, it replaces (overwrites) the existing value associated with that key with the new value
        HashMap<Integer, String> duplicateKey = new HashMap<>();
        duplicateKey.put(1, "Stan");
        duplicateKey.put(2, "Ronak");
        duplicateKey.put(1, "John");
        System.out.println(duplicateKey);
    }
}
