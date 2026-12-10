package collection.linkedhashmap;

import java.util.LinkedHashMap;

public class RemoveReplace {
    public static void main(String[]args){
        // Performing remove and replace operation here:
        LinkedHashMap<Integer,String> removeReplaceOp = new LinkedHashMap<>();
        removeReplaceOp.put(101,"Rocky");
        removeReplaceOp.put(102,"Rohan");
        removeReplaceOp.put(103,"Rohit");
        removeReplaceOp.put(104,"Aditya");
        System.out.println("Original map:"+removeReplaceOp);


        removeReplaceOp.remove(104);
        removeReplaceOp.replace(103,"Ritesh");
        System.out.println("After modifications:"+removeReplaceOp);
    }
}
