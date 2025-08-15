//An array of N numbers is passed as input. The program must print all the LEADERS in the array. A number is a LEADER if it is greater than all the numbers to it's right.
//
//
//
//Note: The rightmost number is always a leader.
//
//
//
//Input Format:
//
//
//The first line contains N numbers, each separated by a space.
//
//
//
//Output Format:
//
//
//The first line contains the LEADERS, each separated by a space.
//
//
//
//Boundary Conditions:
//
//
//        1 <= N <= 9999
//
//
//
//Example Input/Output 1:
//
//
//Input:
//
//
//        10 17 4 3 5 2
//
//
//
//Output:
//
//
//        17 5 2

import java.lang.reflect.Array;
import java.util.*;
public class Day6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        String s = sc.nextLine();
        String ss[] = s.split(" ");
        for(String i : ss){
            int foo = Integer.parseInt(i);
            arr.add(foo);
        }
        System.out.println("Input Received ");
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int n = arr.size();
        pq.add(arr.get(n-1));
        ArrayList<Integer> dus = new ArrayList<>();
        dus.add(arr.get(n-1));
        for(int i = n-2;i>=0;i--) {
            if (arr.get(i) > pq.peek()) {
                dus.add(arr.get(i));
                pq.add(arr.get(i));
            }
        }
        for(int i =dus.size()-1;i>=0;i--){
            System.out.print(dus.get(i)+" ");
        }

    }
}
//public class Day6 {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        String s =sc.nextLine();
//        Stack<Integer> res = new Stack<>();
//        String arr[] = s.split(" ");
//        int n = arr.length;
//        int max = Integer.parseInt(arr[n-1]);
//        res.push(Integer.parseInt(arr[n-1]));
//        for(int i = n-2 ; i>=0;i--){
//            int current = Integer.parseInt(arr[i]);
//            if(current>max){
//                max=current;
//                res.push(current);
//            }
//        }
//        while(!res.isEmpty())
//            System.out.print(res.pop()+" ");
//    }


//}