import java.util.Scanner;

public class Inter_Encrypt {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a string");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder();

        char[] ch = s.toCharArray();
        for(int i =1;i<s.length();i++)
        {
            int a = ch[i-1] - '0';
            int b = ch[i] - '0';
            char c =(char)(Math.abs(a-b) + 'a');
            sb.append(ch[i-1]);
            sb.append(c);
        }
        sb.append(ch[ch.length-1]);
        System.out.println(sb.toString());
    }
}
