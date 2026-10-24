package arrays;

public class SumOfEvenElementsIndex {
    public static void main(String[]args){
        int []arr = {10,50,3,59,95,90};
        int evenIndex =0;
        for(int i=0; i< arr.length; i++){
            if(i % 2 ==0){
                evenIndex+= arr[i];
            }
        }
        System.out.println("Sum of even index elements :"+evenIndex);
    }
}
