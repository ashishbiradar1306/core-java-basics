package collection.customarraylist;

public class Main {

    public static void main(String[] args) {

        // Creating an object of CustomArrayList
        CustomArrayList<Integer> list = new CustomArrayList<>();

        // Adding elements
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(60);
        list.add(70);
        list.add(80);
        list.add(90);
        list.add(100);

        // Displaying elements
        list.display();

        // Checking size and capacity
        System.out.println("Size: " + list.size());
        System.out.println("Capacity: " + list.capacity());

        // Adding the 11th element triggers resizing
        list.add(110);

        // Displaying elements after resizing
        list.display();

        System.out.println("New Size: " + list.size());
        System.out.println("New Capacity: " + list.capacity());

        // Retrieving element at index 2
        System.out.println("Element: " + list.get(2));
    }
}