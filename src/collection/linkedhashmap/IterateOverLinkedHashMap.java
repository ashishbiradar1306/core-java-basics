package collection.linkedhashmap;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;

public class IterateOverLinkedHashMap {
    public static void main(String[]args){
        LinkedHashMap<Integer,String> iteratingMap = new LinkedHashMap<>();
        iteratingMap.put(101,"Ronak");
        iteratingMap.put(102,"Pratamesh");
        iteratingMap.put(103,"Laxman");
        iteratingMap.put(104,"Aditya");

        for(int key : iteratingMap.keySet()){
        System.out.println("Key: "+ key + " "+ "Values: "+ iteratingMap.get(key));
        }

        for(Map.Entry<Integer,String> entry : iteratingMap.entrySet()){
            System.out.println("Key: "+ entry + " "+ "Values: "+ iteratingMap.get(entry));
        }
    }
}
