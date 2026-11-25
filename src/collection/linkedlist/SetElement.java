package collection.linkedlist;

import java.util.LinkedList;
import java.util.ListIterator;
public class SetElement {
    public static void main(String[]args){
        LinkedList<String> cities = new LinkedList<String>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Navi-Mumbai");

        ListIterator strListIterator = cities.listIterator();
        while(strListIterator.hasNext()){
            System.out.print(strListIterator.next()+" ");
        }

        cities.set(0,"Nashik");
        System.out.println();
    }
}
