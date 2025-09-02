package Recursion;

import java.util.Scanner;
//sum of array elements
public class r12 {
    static int sumArray(int[] arr, int idx){
        if(idx == arr.length) return 0;

        //int smallAns = sumArray(arr,idx+1);
        return arr[idx]+ sumArray(arr,idx+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements :");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(sumArray(arr,0));
    }
}
