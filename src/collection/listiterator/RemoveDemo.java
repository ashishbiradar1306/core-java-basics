package collection.listiterator;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.ListIterator;

public class RemoveDemo {
    public static void main(String[] args) {
        List<String> str = new ArrayList<String>(Arrays.asList("A","B","C","D","E"));

        ListIterator<String> listIterator = str.listIterator();
        System.out.println("List " + str);

        System.out.println("Iterating over element in a forward direction :");
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
        listIterator.set("J");
        System.out.println("New List " + str);
    }
}
