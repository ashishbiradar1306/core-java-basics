package collection.foreachloop;

import java.util.ArrayList;

public class DemoTwoForEachLoop {
    public static void main(String[] args) {
        ArrayList<String> strArr = new ArrayList<String>();
        strArr.add("A");
        strArr.add("B");
        strArr.add("C");
        strArr.add("D");
        strArr.add("E");
        System.out.println("Printing orignal list :"+strArr);

        System.out.println();
        System.out.println("Printing using for loop :");
        int elementSize = strArr.size();
        for(int i=0; i<elementSize; i++){
            String getElement = strArr.get(i);
            System.out.print(getElement + " ");
        }
        System.out.println();
        strArr.set(2,"K");
        strArr.set(3,null);
        System.out.println("Updated list :"+strArr);

        System.out.println("Using for each loop :");
        for(String element : strArr){
            System.out.print(element+" ");
        }
    }
}
