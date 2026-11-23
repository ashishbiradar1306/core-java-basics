package collection.linkedlist;
import java.util.LinkedList;
import java.util.Iterator;

public class Demo {
    public static void main(String[]args){
    LinkedList<Integer> arr1 = new LinkedList<Integer>();
    arr1.add(100);
    arr1.add(200);
    arr1.add(300);
    arr1.add(400);
    arr1.add(500);
    Iterator<Integer> iterator = arr1.iterator();
    while(iterator.hasNext()){
        System.out.println(iterator.next());
    }
    }
}
