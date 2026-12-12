package collection.treemap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

// TreeMap maintains keys in natural sorting order by default.
// We can provide a Comparator to define custom sorting logic.
public class TreeMapIterator {
    public static void main(String[]args){
        TreeMap<Integer,String> students = new TreeMap<>();
        students.put(103,"Ashish");
        students.put(102,"Ronak");
        students.put(101,"John");

        // Iterating over a keys
        Iterator<Integer> itr = students.keySet().iterator();
        while(itr.hasNext()){
            System.out.println(itr.next());
        }

        // Iterating over both keys and values
        Iterator<Map.Entry<Integer,String>> itr1 = students.entrySet().iterator();
        while(itr1.hasNext()){
            System.out.println(itr1.next());
        }
    }
}
