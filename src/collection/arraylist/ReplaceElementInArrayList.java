package collection.arraylist;

import java.util.ArrayList;
public class ReplaceElementInArrayList {
    public static void main(String[]args){
        ArrayList<Integer> arr1 = new ArrayList<Integer>();
        arr1.add(11);
        arr1.add(20);
        arr1.add(30);
        arr1.add(40);
        arr1.add(50);
        arr1.set(0,10);
        System.out.println(arr1);
    }
}
