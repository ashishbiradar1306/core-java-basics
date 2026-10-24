package arrays;

public class SumOfOddIndexElements {
    public static void main(String[]args){
        int oddCount=0;
        int [] arr = {20,47,85,56,84,20,45};
        for(int i=0; i< arr.length; i++){
            if(i % 2 != 0){
                oddCount+= arr[i];
            }
        }
        System.out.println("Sum of an odd index elements are :"+oddCount);
    }
}
