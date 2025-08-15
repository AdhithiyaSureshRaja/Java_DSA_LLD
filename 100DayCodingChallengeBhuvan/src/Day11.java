//A top secret message string S containing letters from A-Z (only upper case letters) is encoded to numbers using the following mapping:
//
//        'A' -> 1, 'B' -> 2 and so on till Z -> '26'
//
//The program has to print the total number of ways in which the received message can be decoded.
//
//Input Format:
//
//The first line contains the string S containing numbers.
//
//Output Format:
//
//The first line contains the number of ways in which S can be decoded.
//
//Boundary Conditions:
//
//        1 <= Length of S <= 100
//
//Example Input/Output 1:
//
//Input:
//
//        123
//
//Output:
//
//        3
//
//Explanation:
//
//        1-A 2-B 3-C 12-L 23-W.
//
//        Hence 123 can be decoded as ABC or AW or LC, that is in 3 ways.
//
//Example Input/Output 2:
//
//Input:
//
//        1290
//
//Output:
//
//        0

import java.util.*;
public class Day11{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        if(s.charAt(0)=='0'){
            System.out.println(0);
            return;
        }
        int curr=1,prev=1;
        for(int i=1;i<s.length();i++){
            int temp = curr;
            int ones = s.charAt(i) - '0';
            int twos = Integer.parseInt(s.substring(i-1 ,i+1));
            if(ones==0){
                if(twos!=10 || twos!=20){
                    System.out.println(0);
                    return;
                }else{
                    curr=prev;
                }
            }else if(twos>=10 && twos<=26){curr+=prev;}

            prev=temp;
        }
        System.out.println(curr);



    }
}