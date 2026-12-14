package collection.identityhashmap;

import java.util.IdentityHashMap;
public class IdentityHashMapEx2 {
    public static void main(String[] args)
    {
        String s1 = new String("R");
        String s2 = new String("G");

// Create a IdentityHashMap object.
        IdentityHashMap<String, String> ihmap = new IdentityHashMap<>();

        ihmap.put(s1, "Red");
        ihmap.put(s2, "Green");

        System.out.println("Keys present in IdentityHashMap: " +ihmap.keySet());
        System.out.println("Values present in IdentityHashMap: " +ihmap.values());

// Inserting some more keys and values.
        ihmap.put("P", "Pink");
        ihmap.put("B", "Black");
        ihmap.put("W", "White");
        ihmap.put("O", "Orange");

        System.out.println("\n");
        System.out.println("IdentityHashMap contains key P: " +ihmap.containsKey("P"));

        System.out.println("IdentityHashMap contains value Orange: " +ihmap.containsValue("Orange"));
        System.out.println("Set of mappings contained in ihmap: " +ihmap.entrySet());

        System.out.println("Value corresponding to key W: " +ihmap.get("W"));
        System.out.println("Is IdentityHashMap ihmap empty: " +ihmap.isEmpty());

        ihmap.clear();
        System.out.println("After using clear() method ihmap contains: " +ihmap);
    }
}