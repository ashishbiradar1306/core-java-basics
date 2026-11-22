package collection.arraylist;

import java.util.ArrayList;

public class RetrieveElementFromArrayList {
    public static void main(String[]args){
        ArrayList<Integer> arr1 = new ArrayList<>();
        arr1.add(10);
        arr1.add(20);
        arr1.add(30);
        arr1.add(40);
        arr1.add(50);
        System.out.println(arr1.get(0));
    }
}
