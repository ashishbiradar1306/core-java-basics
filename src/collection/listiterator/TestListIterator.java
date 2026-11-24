package collection.listiterator;

import java.util.*;

public class TestListIterator {
    public static void main(String[]args){
        ArrayList<String> str = new ArrayList<>(Arrays.asList("Ashish","Ashutosh","Ujwal","Laxman"));
        ListIterator<String> lite = str.listIterator();
        while(lite.hasNext()){
            System.out.println(lite.next().toUpperCase());
        }
    }
}
