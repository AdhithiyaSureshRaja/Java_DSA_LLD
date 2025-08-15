import java.util.*;

public class FrogDP {
    public static void main(String[] args){
        int arr[]={30,10,60,10,60,50};
        int n = arr.length;
        System.out.println(recur(arr,n));
    }

    public static int recur(int arr[], int n){
        int dummy[] = new int[n];
        Arrays.fill(dummy,-1);
        return (helper(arr,dummy ,n-1));
    }

    public static int helper(int arr[], int dummy[] , int n ){

        if(n==0){return 0;}
        if(dummy[n]!=-1){return dummy[n];}
        int r = Integer.MAX_VALUE;
        int l = helper(arr,dummy,n-1) + Math.abs(arr[n]-arr[n-1]);
        if(n>1){r = helper(arr,dummy,n-2) + Math.abs(arr[n]-arr[n-2]);}

        return dummy[n] = Math.min(l,r);
    }
}