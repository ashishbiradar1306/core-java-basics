package collection.hashmap;
import java.util.HashMap;

public class EmployeeDetails {
    public static void main(String[]args){
        HashMap<Integer,String> empDetails = new HashMap<>();
        empDetails.put(101,"Ashish");
        empDetails.put(102,"Akshay");
        empDetails.put(103,"Rahul");
        empDetails.put(104,"Rohit");
        empDetails.put(105,"Vivek");
        System.out.println(empDetails);
        System.out.println("Emp ID Exists "+ empDetails.containsKey(103));
        System.out.println("Emp Name Exists "+ empDetails.containsValue("Rahul"));
    }
}
