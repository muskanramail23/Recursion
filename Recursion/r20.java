package Recursion;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

// write  a method to return all its subsequences in an arraylist
// input abc
//  output a,b,c,ab,bc,ac,abc." "
public class r20 {
    static ArrayList<String> getSSQ(String s){
        ArrayList<String> ans = new ArrayList<>();
        //base case
        if(s.length() == 0){
            ans.add("");
            return ans;
        }
        char curr = s.charAt(0);
       ArrayList<String> smallans = getSSQ(s.substring(1));
       for(String ss : smallans){
           ans.add(ss);
           ans.add(curr + ss);
       }
       return ans;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        ArrayList<String> ans = getSSQ(s);
        for(String ss : ans){
            System.out.println(ss);
        }
    }
}
