package arrays;

public class PrintingOddIndexElements {
    public static void main(String[]args){
        int [] arr = {10,20,30,40,50};
        System.out.println("Elements present at odd index are:");
        for(int i= 0; i< arr.length; i++){
            if(i % 2 != 0){
                System.out.println(arr[i]);
            }
        }
    }
}
