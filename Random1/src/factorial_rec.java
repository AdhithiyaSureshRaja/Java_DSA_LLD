import java.util.Scanner;

public class factorial_rec {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to find factorail for:");
        int n = sc.nextInt();

        System.out.println("The foctorial is:" + fact(n));

    }

    static int fact(int n){
        if(n<2){
            return 1;
        }else{
            return n*fact(n-1);
        }
    }

}

