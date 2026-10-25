package arrays;

import java.util.Arrays;

// Swap even odd index elements
public class SwapEvenOddIndex {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        for(int i=0; i<arr.length;i++){
            for(int j=i+1; j<arr.length; j++){
                if(i % 2 == 0 && j % 2 != 0){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
