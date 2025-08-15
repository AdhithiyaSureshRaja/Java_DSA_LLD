import java.util.Scanner;

public class XOR_stuffs {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int a = 3;
        int b = 6;
        System.out.println(  (a^b)   &    -(a&b)   );
    }
}
