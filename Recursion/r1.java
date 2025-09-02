package Recursion;

import java.util.Scanner;

// print all natural numbers from 1 to  n using recursion
public class r1 {
    static void printIncreasing(int n){
        if(n == 1){
            System.out.println(n);
            return;
        }
       // else{
            printIncreasing(n-1);
            System.out.println(n);
        //}
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        printIncreasing(n);
    }
}
