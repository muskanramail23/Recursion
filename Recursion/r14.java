package Recursion;
// given an array of size N and an integer X. the task is to find the indices of the integer X in the array.
public class r14 {
    static void findAllindices(int[] arr,int target,int idx){
        if(idx >= arr.length) return;
        if(arr[idx] == target ){
            System.out.println(idx);
        }
        findAllindices(arr,target,idx+1);
    }
    public static void main(String[] args) {
        int[] arr = {12,3,4,5,3,3};
        int target = 3;
        findAllindices(arr,target,0);
    }
}
