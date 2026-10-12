package basicprograms;
import java.util.Scanner;

public class OddNumber {
    public static void main(String[]args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Please enter a 1 integer number :");
        int num1 = obj.nextInt();
        if(num1 %2 ==0){
            System.out.println("The entered number is even");
        }else{
            System.out.println("The entered number is odd");
        }
    }
}