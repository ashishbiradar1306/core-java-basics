package basicprograms;

// Write a program to find sum of all natural numbers between 1 to n

import java.util.Scanner;

public class SumOfAllNaturalNumbers {
    public static void main(String[]args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Please enter a one integral number :");
        int num = obj.nextInt();
        int sum =0;
        for(int i=1; i<=num; i++){
            System.out.println(i);
            sum = sum + i;
        }
        System.out.println("Sum of all natural numbers are :"+sum);
    }
}
