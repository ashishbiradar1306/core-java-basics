package arrays;

public class FindFirstNegativeElement {
    public static void main(String[]args){
        int [] arr = {10,-50,85,-60,75,95,-225};
        for(int i=0; i< arr.length; i++){
            if(arr[i] <0){
                System.out.println("First negative element is :"+arr[i]);
                break;
            }
        }
    }
}
