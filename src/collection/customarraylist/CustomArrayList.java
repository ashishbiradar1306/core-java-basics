package collection.customarraylist;

public class CustomArrayList<E> {

    // Internal array to store elements
    private Object[] arr;

    // To maintain the actual number of elements
    private int size = 0;

    // Default initial capacity
    private static final int DEFAULT_CAPACITY = 10;

    // Constructor to initialize the array
    public CustomArrayList() {
        arr = new Object[DEFAULT_CAPACITY];
    }

    // Method to add an element
    public void add(E element) {

        // Check whether the array is full
        if (size == arr.length) {
            grow();
        }

        // Insert element at the next available index
        arr[size] = element;

        // Increase the size by 1
        size++;
    }

    // Method to increase the capacity
    private void grow() {

        // Get the current capacity
        int oldCapacity = arr.length;

        // Increase capacity by 50%
        int newCapacity = oldCapacity + (oldCapacity / 2);

        // Create a new array with increased capacity
        Object[] newArr = new Object[newCapacity];

        // Copy all existing elements into the new array
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[i];
        }

        // Replace the old array reference with the new one
        arr = newArr;
    }

    // Method to retrieve an element using index
    @SuppressWarnings("unchecked")
    public E get(int index) {

        // Check whether the index is valid
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid Index");
        }

        // Typecast Object into E and return the element
        return (E) arr[index];
    }

    // Method to return the actual number of elements
    public int size() {
        return size;
    }

    // Method to return the current capacity
    public int capacity() {
        return arr.length;
    }

    // Method to display all elements
    public void display() {

        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }
}