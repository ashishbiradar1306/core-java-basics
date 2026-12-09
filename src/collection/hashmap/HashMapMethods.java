
package collection.hashmap;

import java.util.HashMap;

public class HashMapMethods {

    public static void main(String[] args) {

        HashMap<Integer, String> hashMap = new HashMap<>();
        HashMap<Integer, String> newMap = new HashMap<>();
        HashMap<Integer, String> newMap1 = new HashMap<>();

        newMap1.put(1, "Ronny");
        newMap1.put(2, "Vivek");

        // 1) clear():
        // It removes all key-value pairs from the map.
        hashMap.put(1, "John");
        hashMap.put(2, "Rommy");
        hashMap.put(3, "Ronak");
        hashMap.put(4, "Rohit");

        System.out.println(hashMap);
        hashMap.clear();
        System.out.println(hashMap);

        // 2) isEmpty():
        // It checks whether the map is empty.
        // Returns true if empty, otherwise false.
        System.out.println(hashMap.isEmpty());

        // 3) clone():
        // It creates a shallow copy of the map.
        // Both maps have separate map structures but share
        // references to the same objects stored inside them.
        newMap.put(1, "Ashish");
        newMap.put(2, "Akshay");

        HashMap<Integer, String> clonedMap =
                (HashMap<Integer, String>) newMap.clone();

        System.out.println(newMap);
        System.out.println(clonedMap);

        // 4) entrySet():
        // It returns all key-value pairs in the form of a Set.
        System.out.println(newMap.entrySet());

        // 5) keySet():
        // It returns all keys in the form of a Set.
        System.out.println(newMap.keySet());

        // 6) put():
        // It inserts a key-value pair into the map.
        // If the key already exists, its value gets updated.
        newMap.put(3, "John");
        newMap.put(null, null);

        // 7) putAll():
        // It copies all key-value pairs from one map into another.
        newMap.putAll(newMap1);

        // 8) putIfAbsent():
        // It inserts the value if the key is absent
        // or currently associated with null.
        newMap.putIfAbsent(4, "Ronny");
        System.out.println(newMap);

        // 9) remove(key):
        // It removes the key-value pair associated with the given key.
        newMap.remove(4);

        // 10) remove(key, value):
        // It removes the pair only if both key and value match.
        // Returns true if successfully removed, otherwise false.
        newMap.remove(4, "Ronny");

        System.out.println(newMap.remove(3, "John"));

        // 11) containsValue():
        // It checks whether the given value is present in the map.
        // Returns true if found, otherwise false.
        System.out.println(newMap.containsValue("Rohan"));

        // 12) containsKey():
        // It checks whether the given key is present in the map.
        // Returns true if found, otherwise false.
        System.out.println(hashMap.containsKey(5));

        // 13) equals():
        // It compares two maps based on their key-value pairs.
        // Returns true if both maps contain the same mappings.
        System.out.println(newMap.equals(newMap1));

        // 14) size():
        // It returns the total number of key-value pairs in the map.
        System.out.println(newMap.size());

        // 15) values():
        // It returns all values in the form of a Collection.
        System.out.println(newMap.values());

        // 16) get():
        // It returns the value associated with the given key.
        // Returns null if the key is not found.
        System.out.println(newMap.get(3));

        // 17) replace(key, value):
        // It replaces the existing value associated with the given key.
        // Returns the old value if the key is found, otherwise null.
        System.out.println(newMap.replace(3, "Rinku"));

        // 18) replace(key, oldValue, newValue):
        // It replaces the old value only if the key and old value match.
        // Returns true if replacement is successful, otherwise false.
        System.out.println(newMap.replace(3, "Rinku", "Ronak"));
    }
}
