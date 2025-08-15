import java.util.ArrayList;
import java.util.Scanner;

public class assessmment3_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> curr = new ArrayList<>();
        ArrayList<String> prev = new ArrayList<>();
        int c = 11;
        while(c!=10){
            System.out.println("Enter your choice: ");
            System.out.print(" 1. Add an item to the current list \n" +
                    "2. Remove an item from the current list \n" +
                    "3. Add all items from previous list to current list \n" +
                    "4. Remove all items that were in previous list from current list \n" +
                    "5. Show only common items between current and previous list \n" +
                    "6. Clear current list\n " +
                    "7. Show all items in current list \n" +
                    "8. Show size of current list \n" +
                    "9. Check if current list is empty \n" +
                    "10. Exit");
            c = sc.nextInt();
            sc.nextLine();
            switch (c){
                case 1:
                    System.out.println("Give item name to add:");
                    String item = sc.nextLine();
                    curr.add(item);
                    System.out.println("Element successfully added");
                    break;
                case 2:
                    System.out.println("Give item name to delete:");
                    item = sc.nextLine();
                    curr.remove(item);
                    System.out.println("Element successfully deleted");
                    break;

                case 3:

                    curr.addAll(prev);
                    System.out.println("Element have succefully been added from the prev list");
                    break;
                case 4:
                    curr.removeAll(prev);
                    System.out.println("Elements have been succssfully removed");
                    break;
                case 5:
                    curr.retainAll(prev);
                    System.out.println("These are the common elements");
                case 6:
                    curr.clear();
                    System.out.println("Current list has been emptied");
                case 7:
                    System.out.println(curr);
                    System.out.println("These are the elements in the current list");
                case 8:
                    System.out.println("The size of current list is :" + curr.size());
                case 9:
                    if(curr.isEmpty()){
                        System.out.println("List is Empty");
                    }else{
                        System.out.println("List is not empty");
                    }
                case 10:
                    System.out.println("Exiting.....");
                    return;

            }
        }
    }
}
