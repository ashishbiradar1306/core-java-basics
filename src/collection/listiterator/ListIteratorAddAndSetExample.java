package collection.listiterator;

import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorAddAndSetExample {
    public static void main(String[] args) {

        List<String> str = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        ListIterator<String> listIterator = str.listIterator();

        System.out.println("Iterating over element in a forward direction :");
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
        listIterator.add("E");
        System.out.println(str);
        System.out.println();

        System.out.println("Iterating over element in a backward direction :");
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }
        listIterator.set("J");
        System.out.println(str);
    }
}
