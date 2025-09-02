package Recursion;

import java.util.Scanner;

// given two numbers p & q find the value p^q using a recursive function
public class r6 {
    static int pow(int p, int q){
        if(q == 0){
            return 1;
        }
        return pow(p,q-1) * p;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of p and q : ");
        int p = sc.nextInt();
        int q = sc.nextInt();
        System.out.println(pow(p,q));
    }
}
