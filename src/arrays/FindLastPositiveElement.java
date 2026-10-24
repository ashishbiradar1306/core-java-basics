package arrays;

public class FindLastPositiveElement {
    public static void main(String[]args){
        int [] arr = {10,75,45,-85,95};
        for(int i= arr.length-1; i>=0; i--){
            if(arr[i]>0){
                System.out.println("Last positive number is :"+arr[i]);
                break;
            }
            }
        }
    }
