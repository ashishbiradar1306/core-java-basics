package collection.linkedlist;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class LinkedListAddOperation {
    public static void main(String[]args){
        LinkedList<Integer> strArr = new LinkedList<>();
        strArr.add(1);
        strArr.add(2);
        strArr.add(3);
        strArr.add(4);
        strArr.add(5);

        ListIterator listIterator = strArr.listIterator();
        while(listIterator.hasNext()){
            System.out.print(listIterator.next()+" ");
        }
        System.out.println();
        System.out.println("Size of linked list: " +strArr.size());
        System.out.println("LinkedList insertion oreder: ");
        System.out.println(strArr);

    }
}
