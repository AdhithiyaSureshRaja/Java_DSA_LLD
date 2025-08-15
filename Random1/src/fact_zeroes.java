import java.util.*;
public class fact_zeroes{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int div = 5;
        int n =sc.nextInt();
        while(div<=n){
            count+=n/div;
            div*=5;
        }
        System.out.println(count);
    }
}