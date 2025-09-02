package Recursion;

import java.util.Scanner;

// find gcd using recursion
public class r9 {
   //iterative method
    static int igcd(int a,int  b){

        while( a % b != 0){
            int rem = a % b ;
            a = b;
            b = rem;
        }
        return b;
    }
    //Euclid algorithm
    static int gcd(int a,int b){
        if(b == 0){
            return a;
        }
        return gcd(b,a%b);

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        // brute force taking more time complexity
//        for (int i = a; i >= 1; i--) {
//            if(a % i == 0 &&  b % i ==0){
//                System.out.println(i);
//               break;
//            }
//        }
       // System.out.println(igcd(a,b));
       int ans =  gcd(a,b);
        System.out.println(ans);
        System.out.println("LCM :");
       // int lcm = sc.nextInt();
       int lcm = (a * b) / ans ;
        System.out.println(lcm);
    }
}
