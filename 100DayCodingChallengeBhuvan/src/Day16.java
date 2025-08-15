import java.util.*;
public class Day16{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        while(sc.hasNext()){

            String s = sc.nextLine();
            String s1[] = s.split(" ");
            for(int i =0;i<s1.length;i++){System.out.print((char)(s1[i].length()+'a'-1));}
            System.out.print(" ");
        }
    }
}