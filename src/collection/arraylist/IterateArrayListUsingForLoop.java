package collection.arraylist;

import java.util.ArrayList;
import java.util.Arrays;

public class IterateArrayListUsingForLoop {
    public static void main(String[]args){
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(10,20,30,40,50));
        for(int i=0; i<arr.size(); i++){
            System.out.print(arr.get(i)+" ");
        }
    }
}

