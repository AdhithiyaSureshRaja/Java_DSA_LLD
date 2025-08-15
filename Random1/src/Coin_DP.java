
import java.util.*;

public class Coin_DP {




    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] coins  = {1,4,5};
        System.out.println( min_coins(50,coins)   );


    }

    static ArrayList<Integer> memo = new ArrayList<>();


    public static int min_dont_ignore(int a , int b){
        if(a==Integer.MAX_VALUE){
            return b;
        }
        if(b==Integer.MAX_VALUE){
            return a;
        }
        return Math.min(a,b);
    }



    public static int min_coins(int m,int[] coins){
        if(memo.contains(m)){
            return memo.get(m);
        }


        int ans = 0;
        if(m==0){
            ans = 0;
        }else{
            ans = Integer.MAX_VALUE;
            for(int coin : coins){
                int sub  = m - coin;
                if(sub< 0 ){
                    continue;
                }
                ans = min_dont_ignore(ans , min_coins(sub, coins) +1);
            }
        }
        memo.set(m,ans);
        return ans;
    }




}
