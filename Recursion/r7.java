package Recursion;

import java.util.Scanner;

// given a number and a value k ,print k multiples of number
//constraint k != 0
// like number = 12 and k = 5
// output 12, 24, 36 , 48 ,60
public class r7 {
    static void printMultiples(int n , int k){
        if(k == 0) return ;
//        if(k == 1){
//            System.out.println(n);
//            return;
//        }
        printMultiples(n,k-1 );
        System.out.println();
        System.out.print(n * k);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter value of n and k : ");
        int n = sc.nextInt();
        int k = sc.nextInt();
        printMultiples(n,k);
    }
}
