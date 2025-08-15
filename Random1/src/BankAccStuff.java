import java.util.*;

class BankAcc{
    private double balance;
    private String name;
    private int cardNo;
    private int password;


    void deposit(double amount){
        balance+=amount;
    }
    void withdraw(double amount){
        if(amount  > balance){
            System.out.println("Insufficient Balance");
        }
        else{
            balance-=amount;

        }
    }
    void checkbalance(){
        System.out.println(balance);
    }
    public BankAcc(String name , double balance){
        this.balance = balance;
        this.name = name;
    }
}

public class BankAccStuff {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        //bank account
        System.out.println("Enter your name");
        String name = sc.next();
        System.out.println("Enter the initial amount you would like to Deposit");
        double a = sc.nextInt();
        BankAcc b1 = new BankAcc(name,a);
        int done;
        do {
            System.out.println("What operation would you like to do?");
            System.out.println("1.Deposit 2.Withdraw 3.CheckBalance 4.DeleteAcc 5.Create new Account");
            int op = sc.nextInt();
            switch(op){
                case 1:
                    System.out.println("Enter the amount to Deposit");
                    int amount = sc.nextInt();
                    b1.deposit(amount);
                    break;
                case 2:
                    System.out.println("Enter the amount to withdraw");
                    amount = sc.nextInt();
                    b1.withdraw(amount);
                    break;
                case 3:
                    b1.checkbalance();
                    break;
                case 4:
                    System.out.println("Account will be deleted");
                    b1=null;
                    break;
                case 5:
                    //create an account
                    System.out.println("Enter your name");
                    name = sc.next();
                    System.out.println("Enter the initial amount you would like to Deposit");
                    a = sc.nextInt();
                    BankAcc b2 = new BankAcc(name,a);
                    break;



            }

            System.out.println("Do you want to continue? \n 1 for yes 0 for no");
            done=sc.nextInt();
        }while (done>=1);

    }
}
