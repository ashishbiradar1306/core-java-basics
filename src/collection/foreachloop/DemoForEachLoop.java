package collection.foreachloop;

import java.util.ArrayList;
import java.util.Arrays;

public class DemoForEachLoop {
    public static void main(String[]args){
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1,2,3,4,5));
        for(int element : arr){
        System.out.println(element);
        }
    }
}
