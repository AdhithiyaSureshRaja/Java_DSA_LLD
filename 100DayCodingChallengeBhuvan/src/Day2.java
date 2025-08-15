//Given an array and a threshold value find the output.
//
//Input: {5,8,10,13,6,2}
//
//Threshold = 3
//
//Output count = 17
//
//Explanation:
//
//Number          Parts               Counts
//
//5                           {3,2}                 2
//
//        8                   {3,3,2}               3
//
//        10                  {3,3,3,1}           4
//
//        13                {3,3,3,3,1}        5
//
//        6                      {3,3}                 2
//
//        2                   {2}                    1
//
//Input Format
//
//N - no of elements in an array
//
//Array of elements
//
//Threshold value
//
//Output Format
//
//Display the count
//
//Sample Input 1
//
//        6
//
//        5 8 10 13 6 2
//
//        3
//
//Sample Output 1
//
//        17
//
//
//
//Array - > fixed size -> primitive datatype
//ArrayList -> variable size -> Non primitive Datatype
import java.util.*;
class Day2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
//        int arr[] = new int[n];
//        for(int i=0;i<n;i++){
//            arr[i] = sc.nextInt();
//        }

        ArrayList<Integer> arr = new ArrayList<>();

        String s = sc.nextLine();
        String[] strings = s.split(" ");
        for(int i = 0; i< strings.length; i++){
            arr.add(Integer.parseInt(strings[i]));
        }
        System.out.println(arr);

        int count = 0;
        for (int i = 0 ; i<arr.size();i++){
            int num = arr.get(i);
            if(num%t==0){
                count+=num/t;
            }else{
                count+=1;
                count+=num/t;
            }
        }

        System.out.println(count);


    }
}
// 5 /3 -> 3 2 -> count= count+2; rem ->1
// [ "apple" , "banana"]


// arraylist -> arr.size(); arr.get(i) arr.put(;
// arr[i] -> arr.length;    arr[i]
// String -> string.length();   strings.charAt(i); evelin.deleteCharAt()
