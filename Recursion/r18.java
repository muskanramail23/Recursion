package Recursion;

import java.util.Scanner;

// print reverse of a string using recursion
public class r18 {
    static String reverse(String str){
        if(str.length() == 0) return "";
        String smallans = reverse(str.substring(1));
        return smallans + str.charAt(0);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reverse(s));
    }
}
