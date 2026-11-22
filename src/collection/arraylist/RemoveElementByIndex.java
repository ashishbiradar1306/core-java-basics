package collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class RemoveElementByIndex {
    public static void main(String[]args){
        ArrayList<Integer> arr1 = new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
        arr1.remove(4);
        System.out.println(arr1);


    }
}
