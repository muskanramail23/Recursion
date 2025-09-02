package Recursion;

import java.util.Scanner;

// given a number , find the sum of natural numbers till n but with alternate sign
// that means if n = 5 then you have to return 1-2+3-4+5 =3
//constraint 0 <= n <= 10^6
public class r8 {
    static int printSeriesSum(int n){
        if(n == 0 ) return 0;
        return printSeriesSum(n-1) + n ;
    }
    static int printAlternateSeriesSum(int n){
         if(n == 0) return 0;
         if(n % 2 == 0){
           return printAlternateSeriesSum(n-1) -n;
         }
         else
             return printAlternateSeriesSum(n-1) +n;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter n :");
        int n = sc.nextInt();
        System.out.println("Simple series sum :  ");
        System.out.println(printSeriesSum(n));
        System.out.println("Alternate series sum : ");
        System.out.println(printAlternateSeriesSum(n));
    }
}
