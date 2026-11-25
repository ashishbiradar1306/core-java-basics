package collection.linkedlist;

import java.util.LinkedList;
import java.util.ListIterator;

public class GetElement {
    public static void main(String[]args){
        LinkedList<String> strArr = new LinkedList<>();
        strArr.add("Ashish");
        strArr.add("Ashutosh");
        strArr.add("Aditya");

        ListIterator<String> listIterator = strArr.listIterator();
        while(listIterator.hasNext()){
            System.out.print(listIterator.next()+" ");
        }
        String city = strArr.get(0);
        System.out.println();
        System.out.println(city);
    }
}
