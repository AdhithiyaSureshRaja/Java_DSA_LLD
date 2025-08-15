import java.util.*;
public class window_diff {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr = {1,2,4,7,10};
        int k = 2;
        int i=0;
        int j =1;
        while(i<j){
            int diff = arr[j] - arr[i];

            if(diff<k){
                j++;
            }else if(diff>k){
                i++;

            }else{
                System.out.println("("+arr[i]+" ,"+arr[j]+")");
                break;
            }

        }

    }
}
