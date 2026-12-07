package collection.iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class IterateOverArrayList {
    public static void main(String[]args){
        ArrayList<String> str = new ArrayList<String>(Arrays.asList("Ashish","Ashutosh","Ujwal","Laxman"));
        Iterator<String> iterator = str.iterator();

        while(iterator.hasNext()){
            System.out.print(iterator.next().toUpperCase()+" ");
        }
        System.out.println();
    }
}
