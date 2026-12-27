package collection.identityhashmap;
import java.util.HashMap;
import java.util.IdentityHashMap;

class IdentityHashMapex1{
    public static void main(String[]args){
        String s1 = new String("Red");
        String s2 = new String("Red");

        HashMap<String,String> hmap = new HashMap<>();

        hmap.put(s1,"Red");
        hmap.put(s2,"Red");

        System.out.println("Keys present in hash map :"+hmap.keySet());
        System.out.println("Values present in hash map:"+hmap.values());

        IdentityHashMap<String,String> imap = new IdentityHashMap<>();

        imap.put(s1,"Red");
        imap.put(s2,"Red");

        System.out.println("Keys present in identity hash map:"+imap.keySet());
        System.out.println("Values present in identity hash map:"+imap.values());

    }
}

/*
In HashMap:

To store an entry, HashMap uses the hashCode()
and equals() methods to compare keys.

If two different key objects have the same hashCode()
and are equal according to equals(), HashMap does
not store both keys.

It retains the existing key and updates its value.
*/

/*
In IdentityHashMap:

To store an entry, IdentityHashMap compares keys
based on their references using the == operator.

If two keys have different references, it stores
both keys, even if their content is the same.

If both keys have the same reference, it updates
the existing value.
*/