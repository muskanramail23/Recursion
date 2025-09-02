package Recursion;
//print the  value in an array recursively (using recursion)
public class r10 {
    static void printArray(int[] arr, int idx){
        //base case
        if(idx == arr.length) return;
        System.out.println(arr[idx]);   // self work
        printArray(arr,idx+1);
    }

    public static void main(String[] args) {
        int[] arr = {5,6,7,8};
        printArray(arr,0);
    }
}
