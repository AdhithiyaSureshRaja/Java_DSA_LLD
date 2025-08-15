class BankAccount{

    double balance;
    int AccNo;

    void deposit(double amount){
         balance+=amount;
    }

    void withdraw(double amount){
        if(amount>balance){
            System.out.println("Insufficient Balance");
        }else{
            balance-=amount;
        }
    }

    void checkbalance(){
        System.out.println(balance);
    }
}


class SavingsAccount extends BankAccount{

    double interest;
    int rate;
    String whencompund;

}