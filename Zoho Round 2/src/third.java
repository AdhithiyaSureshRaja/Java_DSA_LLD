import java.util.*;
public class third {


     static int con[] = {0,0};

    public static boolean isValid(String s){
        Stack<Character> stk = new Stack<>();
        for(int i = 0;i<s.length();i++){
            Character c = s.charAt(i);
            if(Character.isLowerCase(c)){
                con[1]=1;
                break;
            }
            else if(c=='('){
                stk.push(c);
            }else{
                if(stk.isEmpty()){
                    return false;
                }else{
                    stk.pop();
                }
            }
            if(stk.isEmpty())con[0]=1;
        }




        if(con[0]==1 && con[1]==1){
            return true;
        }else{
            return false;
        }
    }







    public static void main(String arg[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();
        int i = 0;
        int j = s.length();

        while(i!=j){
            //System.out.println("it works");
            if(isValid(s.substring(i,j))){
                System.out.println(j-i+1);
                break;
            }else{
                if(con[1]==0){
                    System.out.println(0);
                    break;
                }
                if(!isValid(s.substring(i,j))){
                    //System.out.println("noawid");
                    j--;

                }
            }
            //System.out.println("here");
        }

        System.out.println(j-i);


    }
}
