package arrays;

public class CountDivisibleByNumber {
    public static void main(String[]args){
        int [] arr = {10,50,78,50,60,45};
        int count =0;
        int number=10;
        for(int i=0; i< arr.length; i++){
            if(arr[i] % number == 0){
                count++;
            }
        }
        System.out.println("The elements of an array is divisible by 10 occurred :"+count + "\tTimes");
    }
}
