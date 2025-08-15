import java.util.*;
public class Day15
{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        while(n-->0){
            Stack<Character> stk = new Stack<>();
            String s = sc.nextLine();
            char[] ch = s.toCharArray();
            for(char i : ch){
                if(i!='^'){
                    stk.push(i);
                }else{
                    if(!stk.isEmpty()){stk.pop();}
                }
            }

            if(stk.isEmpty()){
                System.out.println("-1");
            }
            else{
                StringBuilder s1 = new StringBuilder();
                while(!stk.isEmpty()){
                    s1.append(stk.pop());
                }
                s1=s1.reverse();
                System.out.println(s1);
            }


        }


    }
}