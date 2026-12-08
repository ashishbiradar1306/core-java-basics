package collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class CheckElementExists {
    public static void main(String[]args){
        ArrayList<Integer> arr = new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
        System.out.println(arr.contains(20));
    }
}

