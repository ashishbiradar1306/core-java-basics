package collection.treemap;
import java.util.TreeMap;

// TreeMap methods:
public class TreeMapMethods {
    public static void main(String[] args) {
        TreeMap<Integer, String> empDetails = new TreeMap<>();
        TreeMap<Integer, String> empDetails1 = new TreeMap<>();

        empDetails.put(101, "Ashish");
        empDetails.put(102, "Aadi");
        empDetails.put(105, "Rohit");
        empDetails.put(106, "Rahul");
        empDetails.put(107, "Rakesh");

        empDetails1.put(111, "Rushikesh");
        empDetails1.put(112, "Rushi");


        // empDetails.clear(); - clears the complete keys and values
        empDetails.put(109,"Nagesh"); // Used to insert the key's and value
        empDetails.putAll(empDetails1); // To insert the element of the Another map


    }
}
