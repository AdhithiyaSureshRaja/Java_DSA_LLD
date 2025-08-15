//Given a number N, the program must print if N is a step number or not. (A step number is a number which has a digit which is either 1 more or 1 less than the previous digit).
//
//Input Format:
//
//The first line contains N.
//
//Output Format:
//
//The first line contains yes or no
//
//Boundary Conditions:
//
//        10 <= N <= 99999999
//
//Example Input/Output 1:
//
//Input:
//
//        1212343
//
//Output:
//
//yes
//
//Example Input/Output 2:
//
//Input:
//
//        342345
//
//Output:
//
//no
//
//Explanation:
//
//The difference between 2 and 4 is NOT 1.

import java.util.*;
class Day4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int count=1;
        char ch[] = s.toCharArray();
        int n = ch.length;
        for(int i =0;i<n-1;i++){
            if((ch[i]+1)==ch[i+1] || (ch[i]-1)==ch[i+1]){
                count++;
            }

        }
        if(count==n){
            System.out.print("yes");
        }
        else{
            System.out.print("no");
        }

    }
}