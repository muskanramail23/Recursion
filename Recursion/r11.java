package Recursion;
//print the maximum value in an array
import java.util.Scanner;

public class r11 {
    static int maxArray(int[] arr,int idx){
        if(idx == arr.length-1) return arr[idx];
        //small problem
        int smallAns = maxArray(arr,idx+1);
        return Math.max(arr[idx],smallAns);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number array elements ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Elements are :");
        for(int i = 0; i< n ;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(maxArray(arr,0));
    }
}
