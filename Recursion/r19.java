package Recursion;

import java.util.Scanner;
import java.util.stream.StreamSupport;

// check the given string is palindrome aur not
// dad mom madam etc
public class r19 {
    // using reverse method
    static String reverse(String str){
        if(str.length() == 0) return "";
        String smallans = reverse(str.substring(1));
        return smallans + str.charAt(0);
    }
    // without using reverse method
    static boolean palindrome(String str,int l, int r){
        if(l >= r) return true;
        return (str.charAt(l) == str.charAt(r) && palindrome(str,l+1,r-1));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        String rev = reverse(s);
//        if(rev.equals(s)){
//            System.out.printf("%s is Palindrome", s);
//        }
//        else{
//            System.out.printf("%s is not Palindrome",s);
//        }
        System.out.println(palindrome(s,0,s.length()-1));
    }
}
