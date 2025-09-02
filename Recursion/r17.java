package Recursion;

import java.util.Scanner;

// remove all occurrences of a from the given string
public class r17 {
   // without using index
    static String removeA2(String str){
        if(str.length() == 0) return "";
        String smallAns = removeA2(str.substring(1));
        char currentchar = str.charAt(0);
        if(currentchar != 'a'){
            return currentchar + smallAns;
        }
        else return smallAns;
    }
    // using index
    static String removeA(String str, int idx){
       if(idx == str.length()) return "";
       String smallwork = removeA(str,idx+1);
       char currentchar = str.charAt(idx);
       if(currentchar != 'a'){
           return currentchar + smallwork;
       }
       else return smallwork;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
       // System.out.println(removeA(str,0));
        System.out.println(removeA2(str));
    }
}
