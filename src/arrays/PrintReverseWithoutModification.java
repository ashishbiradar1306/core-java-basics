package arrays;

public class PrintReverseWithoutModification {
    public static void main(String[]args){
        int [] arr = {10,50,40,60,20};
        for(int i= arr.length-1; i>=0; i--){
            System.out.print(arr[i]+" ");
        }
    }
}
