package Recursion;
// give all the subsequences of  a string with using a void function no arraylist usage
public class r21 {
    static void printSSQ(String s, String currAns){
        if(s.length() == 0){
            System.out.println(currAns);
            return;
        }
        char curr = s.charAt(0);
        String remString = s.substring(1);
        // curr char chooses to be a part of currAns
        printSSQ(remString, currAns + curr);
        //curr char does not choose to be a part of currAns
        printSSQ(remString,currAns);
    }
    public static void main(String[] args) {
        String s = "abc";
        printSSQ(s,"");
    }
}
