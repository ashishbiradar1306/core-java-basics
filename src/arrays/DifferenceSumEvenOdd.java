package arrays;

public class DifferenceSumEvenOdd {
    public static void main(String[]args){
        int evenCount=0;
        int oddCount=0;

        int [] arr = {10,50,48,60,80,85,49};
        for(int i=0; i< arr.length; i++){
            if(arr[i] % 2 == 0){
                evenCount++;
            }else{
                oddCount++;
            }
        }
        System.out.println("Even elements :"+evenCount);
        System.out.println("Odd Elements :"+ oddCount);
    }
}
