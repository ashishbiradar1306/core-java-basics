package collection.listiterator;

import java.util.Arrays;
import java.util.ListIterator;
import java.util.LinkedList;

public class TestTwoListIterator {
    public static void main(String[]args){
        LinkedList<String> str = new LinkedList<>(Arrays.asList("A","B","C","D","E"));
        ListIterator itr = str.listIterator();

        // Traversing elements in forward direction
        System.out.println("Traversing elements in forward direction :");
        while(itr.hasNext()){
            System.out.print(itr.next()+" ");
        }

        // Traversing elements in backward direction
        System.out.println();
        System.out.println("Traversing elements in backward direction :");
        while(itr.hasPrevious()){
            System.out.print(itr.previous()+" ");
        }
    }
}
