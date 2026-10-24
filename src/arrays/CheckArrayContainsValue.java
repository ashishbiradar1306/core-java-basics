package arrays;

/*
Write a Java program to check whether a given element is present in an integer array.
        - Create an integer array containing {10, 20, 30, 40, 50}.
        - Check whether the element 70 exists in the array.
        - Print "Array contains the element" if it exists; otherwise, print "Array does not contain the element"
 */

public class CheckArrayContainsValue {
    public static void main(String[] args) {
        int[] arr6 = {10, 20, 30, 40, 50};
        boolean found = false;
        for (int i = 0; i < arr6.length; i++) {
            if (arr6[i] == 70) {
                found = true;
            }
        }
            if (found) {
                System.out.println("Array contains the element");
            } else {
                System.out.println("Array not contains the element");
            }
        }
    }

