import java.util.*;
public class Day14
{
    public  static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        String s1=sc.nextLine();
        char[] ch1=s1.toCharArray();
        String s2=sc.nextLine();
        char[] ch2=s2.toCharArray();
        int n1=s1.length();
        int n2=s2.length();
        int count=0;
        int index=-1;
        StringBuilder ans = new StringBuilder();
        for(int j =0;j<n2;j++){
            for(int i =0;i<n1;i++){
                if(ch1[i]==ch2[j] && i>index){
                    ans.append(ch1[i]);
                    count++;
                    index= i;
                    break;
                }
            }
        }
        //System.out.println(count+"\n"+n2);
        //System.out.println(ans);
        if(count==n2){
            System.out.print("YES");
        }

        else{
            System.out.print("NO");

        }

    }
}