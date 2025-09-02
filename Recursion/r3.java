package Recursion;

import java.util.Scanner;

// finding factorial
public class r3 {
    static int  fact(int n){
          if(n == 0){
              return 1;
          }
          return n * fact(n-1);
//          int smallAns = fact(n-1);
//          int ans = n*smallAns;
//          return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int n = sc.nextInt();
        System.out.println(fact(n));
    }
}
