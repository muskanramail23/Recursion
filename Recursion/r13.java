package Recursion;
// linear search
public class r13 {
    static boolean lsearch(int arr[], int x, int idx){
        if(idx >= arr.length) return false;
        if(arr[idx] == x){
            return true;
        }
      return lsearch(arr,x,idx+1);
    }
    static int findindex(int arr[], int x, int idx){
        if(idx >= arr.length) return -1;
        if(arr[idx] == x){
            return idx;
        }
        return findindex(arr,x,idx+1);
    }
    public static void main(String[] args) {
        int[] arr = {4,5,6,2,3};
        int x = 5;
        if(lsearch(arr,x,0)){
            System.out.println("Yes");
        }
        else{
            System.out.println("No");
        }
        System.out.println(findindex(arr,x,0));
    }
}
