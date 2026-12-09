package collection.hashmap;

import java.util.HashMap;

public class MobileNumberSearching {
    public static void main(String[] args) {

        // Map is a good choice when we frequently perform searching and retrieving operations.
        // Real-world example: In a mobile Contacts application, we frequently search for a person's
        // mobile number using their name. So, we store the person's name as a key and mobile number
        // as a value. Whenever we search using a name, we can efficiently retrieve the corresponding
        // mobile number.

        HashMap<String, Long> phone = new HashMap<>();
        phone.put("Ashish", 8010999899l);
        phone.put("Akshay", 7499634344l);
        phone.put("Nitin", 7709446995l);
        phone.put("Nikhil", 7058165916l);

        System.out.println(phone);
        System.out.println(phone.get("Ashish"));
        System.out.println(phone.get("Akshay"));
        System.out.println(phone.get("Nitin"));
        System.out.println(phone.get("Nikhil"));

    }
}
