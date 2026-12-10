/*
Example 2: Let’s write a Java program where we will create LinkedHashMap instance with the third argument of constructor set to true.
        The mappings En=English, Hi=Hindi, Ta=Tamil, De=German, Fr=French will be inserted into this object and entries will be displayed on the console.
        Look at the program code to understand better. */

// In this example, we demonstrate both insertion order
// and access order in LinkedHashMap using the accessOrder parameter.

package collection.linkedhashmap;

import java.util.LinkedHashMap;

public class LinkedHashMap2 {
    public static void main(String[] args) {

        // In This first linkedHashMap we are using accessOrder as a false then means It maintains the insertion order
        LinkedHashMap<Integer, String> linkedHashMap2 = new LinkedHashMap<>(16, 0.75f, false);
        linkedHashMap2.put(1, "Ashish");
        linkedHashMap2.put(2, "Akshay");
        linkedHashMap2.put(3, "Nitin");
        linkedHashMap2.put(4, "Nikhil");

        System.out.println(linkedHashMap2.get(1));
        System.out.println(linkedHashMap2.get(2));
        System.out.println(linkedHashMap2.get(3));
        System.out.println(linkedHashMap2.get(4));
        System.out.println(linkedHashMap2);

// In the second LinkedHashMap, we set accessOrder to true,
// which means it maintains the order from least recently
// accessed to most recently accessed.

        LinkedHashMap<Integer, String> linkedHashMap3 = new LinkedHashMap<>(16, 0.75f, true);
        linkedHashMap3.put(1, "John");
        linkedHashMap3.put(2, "Ronny");
        linkedHashMap3.put(3, "Rohan");
        linkedHashMap3.put(4, "Vivek");
        System.out.println(linkedHashMap3.get(5));
        System.out.println(linkedHashMap3.get(3));
        System.out.println(linkedHashMap3.get(4));
        System.out.println(linkedHashMap3.get(1));
        System.out.println(linkedHashMap3);


    }
}
