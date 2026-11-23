package collection.vector;

import java.util.Arrays;
import java.util.Vector;
import java.util.Iterator;
public class Demo {
    public static void main(String[] args) {
        Vector<Integer> arr = new Vector<Integer>(Arrays.asList(10,20,30,40,50));
        Iterator<Integer> iterator = arr.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
