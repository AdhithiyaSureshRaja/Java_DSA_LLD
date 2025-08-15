//Given a number, convert it into corresponding alphabet.
//
//        Input                 Output
//
//1                           A
//
//26                         Z
//
//27                         AA
//
//676                      YZ
//
//
//
//Input Format
//
//Input is an integer
//
//Output Format
//
//Print the alphabets
//
//        Constraints
//
//1 <= num <= 4294967295
//
//Sample Input 1
//
//        26
//
//Sample Output 1
//
//Z
import java.util.*;
class Day3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int ones = sc.nextInt();
        sc.nextLine();
        int count = 0;
        for (int i =0; i<size ;i++){
            int curr = sc.nextInt();
            System.out.print(curr+" ");
            if(curr==1) {
                count++;
            }else{
                count=0;
                continue;
            }
            if(count==ones){
                System.out.print(0+" ");
                count=0;
            }
        }


    }
}
