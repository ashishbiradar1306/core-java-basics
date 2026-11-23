package collection.stack;

import java.util.Stack;
import java.util.Iterator;

public class Demo {
    public static void main(String[] args) {
        Stack<Integer> arr = new Stack<Integer>();
        arr.push(1000);
        arr.push(2000);
        arr.push(3000);
        System.out.println(arr.pop());
    }
}