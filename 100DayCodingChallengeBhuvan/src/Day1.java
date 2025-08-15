//Given an array of numbers and a window of size k. Print the maximum of numbers inside the window for each step as the window moves from the beginning of the array.
//
//Input Format
//
//Input contains the array size, no of elements and the window size
//
//Output Format
//
//Print the maximum of numbers
//
//        Constraints
//
//1 <= size <= 1000
//
//Sample Input 1
//
//        8
//
//        1 3 5 2 1 8 6 9
//
//        3
//
//Sample Output 1
//
//        5 5 5 8 8 9

import java.util.*;
public class Day1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int len = sc.nextInt();
        int arr[] = new int[len];
        for(int i =0;i<len;i++){
            arr[i] = sc.nextInt();
        }
        int win = sc.nextInt();
        for(int i =0;i<len-win+1;i++){
            int max=0;
            for(int j =i;j<i+win;j++){
                max = Math.max(max,arr[j]);
            }
            System.out.print(max+" ");
        }
    }
}
