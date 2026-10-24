package basicprograms;
import java.util.Scanner;

public class SumOfAllOddNumber {
    public static void main(String[]args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Please enter number:");
        int num = obj.nextInt();
        int sum =0;
        for(int i=1; i<=num; i++){
            if(num % 2 == 0){
                System.out.println(num);
            }
            sum = sum + 1;
        }
        System.out.println();
    }
}
