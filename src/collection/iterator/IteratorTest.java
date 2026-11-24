package collection.iterator;

import java.util.Arrays;
import java.util.Iterator;
import java.util.ArrayList;

public class IteratorTest {
    public static void main(String[]args){
        ArrayList  str1 = new ArrayList(Arrays.asList("A","B","C","D","E"));
        Iterator<String> itr = str1.iterator();
        while(itr.hasNext()){
            String str = itr.next();
            System.out.print(str +" ");
        }
    }
}
