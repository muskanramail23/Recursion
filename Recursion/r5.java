package Recursion;

import java.util.Scanner;

//given an integer , find out the sum of its digits using recursion
//1234 = 10
public class r5 {
    static int countDigits(int n){
        int c = 0;
        for(int i = 0 ;i<= n;i++) {
            n = n / 10;
            c++;
        }
        return c = c++ + n ;
    }

    static int sumOfDigits(int n){
        if(n >= 0 && n<= 9){
            return n;
        }
        return sumOfDigits(n/10) + n % 10;

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int n = sc.nextInt();
        System.out.println(sumOfDigits(n));
        System.out.println("couting of digits :");
        System.out.println(countDigits(n));
    }
}
