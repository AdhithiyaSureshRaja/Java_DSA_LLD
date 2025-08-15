import com.sun.security.jgss.GSSUtil;

import java.util.*;
public class prime {
    public static void main(String[] agrs){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(isPrime(n)){
            System.out.println("True!It is a Prime Number.");
        }else{
            System.out.println("False!It is not a Prime Number.");

        }
    }

    public static boolean isPrime(int n){
        if(2>n){return false;}
        int flag = 0;
        for(int i = 2;i<n/2+1;i++){
            if(n%i==0){flag=1;break;}
        }
        if(flag==1){return false;}
        else{ return true;}


    }
}
