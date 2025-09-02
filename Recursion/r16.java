package Recursion;

import java.util.ArrayList;

// find all index using arraylist
public class r16 {
    static ArrayList<Integer> allindices(int[] a,int n,int target,int idx){
        //base case
        if(idx >= n){
            return new ArrayList<Integer>();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        //self work
        if(a[idx] == target){
            ans.add(idx);
        }
        //recursive work
        ArrayList<Integer> smallAns = allindices(a,n,target,idx+1);
        ans.addAll(smallAns);
        return ans;
    }
    public static void main(String[] args) {
        int[] a = {1,2,4,4,5,4};
        int target = 4;
        int n = a.length;
        ArrayList<Integer> ans = allindices(a,n,target,0);
        for(Integer i : ans){
            System.out.println(i);
        }
    }
}
