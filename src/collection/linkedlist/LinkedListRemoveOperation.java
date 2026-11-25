package collection.linkedlist;

// Let’s write a Java program in which we will remove an element from the Linkedlist
// We can also remove an element at a specified index, or remove the first or last element in the linked list.

import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListRemoveOperation {
    public static void main(String[]args){
        LinkedList<String> strArr = new LinkedList<>();
        strArr.add("Pune");
        strArr.add("Mumbai");
        strArr.add("Chennai");
        System.out.println("Printing original list : "+strArr);

        strArr.remove(1);
        strArr.pollFirst();
        System.out.println("Printing modified list : "+strArr);
        strArr.pollLast();
        System.out.println(strArr);
    }
}
