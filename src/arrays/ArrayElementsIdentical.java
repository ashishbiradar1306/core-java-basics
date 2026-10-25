package arrays;

public class ArrayElementsIdentical {
    public static void main(String[]args){
        int []arr1 = {1,2,3,4,5};
        int []arr2 = {6,7,8,1,2};
        int count=0;
        for(int i=0; i<arr1.length; i++){
            for(int j=0; j<arr2.length; j++){
                if(arr1[i] == arr2[j]){
                    System.out.println("Duplicate elements occurred in array are :" + arr1[i]);
                }
            }
        }
//        System.out.println("Duplicate elements occurred in array are :"+count +" ");
    }
}
