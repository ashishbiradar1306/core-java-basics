package collection.listiterator;

import java.util.Arrays;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.List;

class ListIteratorTest {
    public static void main(String[] args) {
        List<String> str = new ArrayList<String>(Arrays.asList("Yellow", "Red", "Orange", "White", "Black"));
        ListIterator<String> strIterator = str.listIterator();
        System.out.println("Traversing elements in forward direction :");
        while (strIterator.hasNext()) {
            int index = strIterator.nextIndex();
            String element = strIterator.next();
            System.out.println("Index = " + index + " , Element = " + element);
        }
        System.out.println("Traversing elements in backward direction :");
        while(strIterator.hasPrevious()){
            int index = strIterator.previousIndex();
            String element = strIterator.previous();
            System.out.println("Index = " + index + " , Element = " + element);
        }
    }
}