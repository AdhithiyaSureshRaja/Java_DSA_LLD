import java.util.*;
public class assessment3_1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Map<String,Integer> PhoneBook = new HashMap<>();

        while(true){
            System.out.println("Enter what you want to do:");
            System.out.println("1.Add new contact = 1 \n2.Search for Contact = 2\n3.Finish = -1 ");
            int c = sc.nextInt();
            sc.nextLine();
            switch(c){
                case 1:
                    System.out.println("Enter a name:");
                    String n = sc.nextLine();
                    System.out.println("Enter a number: ");
                    int no = sc.nextInt();
                    sc.nextLine();
                    PhoneBook.put(n,no);
                    System.out.println("The contact has been successfully added.");

                    break;

                case 2:
                    System.out.println("Enter a name: ");
                    n = sc.nextLine();
                    if(PhoneBook.containsKey(n)){
                        System.out.println(PhoneBook.get(n));
                    }else{
                        System.out.println("The person doesn't exist.");
                    }
                    break;
                case -1:
                    System.out.println("Exiting......");
                    return;


            }

            if(c==-1){
                break;
            }



        }



    }
}
