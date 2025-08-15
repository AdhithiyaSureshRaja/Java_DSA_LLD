package LibrarySystemLongCoding;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Borrowable> items = new ArrayList<>();
        User user = new User("John");



        int choice;
        do {
            System.out.println("\n--- Library Menu ---");
            System.out.println("1. Display All Items");
            System.out.println("2. Borrow Item");
            System.out.println("3. Return Item");
            System.out.println("4. Show Borrowed Items");
            System.out.println("5. Add New Item");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    int i = 1;
                    for (Borrowable item : items) {
                        System.out.print(i++ + ". ");
                        ((LibraryItem) item).displayInfo();
                        System.out.println("   Status: " + (item.isBorrowed() ? "Borrowed" : "Available"));
                    }
                    break;

                case 2:
                    System.out.print("Enter item number to borrow: ");
                    int borrowIndex = sc.nextInt() - 1;
                    if (borrowIndex >= 0 && borrowIndex < items.size()) {
                        if (items.get(borrowIndex).borrowItem(user)) {
                            System.out.println("Item borrowed successfully.");
                        } else {
                            System.out.println("Item is already borrowed.");
                        }
                    } else {
                        System.out.println("Invalid item number.");
                    }
                    break;

                case 3:
                    System.out.print("Enter item number to return: ");
                    int returnIndex = sc.nextInt() - 1;
                    if (returnIndex >= 0 && returnIndex < items.size()) {
                        if (items.get(returnIndex).returnItem(user)) {
                            System.out.println("Item returned successfully.");
                        } else {
                            System.out.println("You can't return this item.");
                        }
                    } else {
                        System.out.println("Invalid item number.");
                    }
                    break;

                case 4:
                    user.displayBorrowedItems();
                    break;

                case 5:
                    System.out.println("Add new item:\n1. Book\n2. Magazine");
                    int type = sc.nextInt();
                    sc.nextLine(); // consume newline

                    System.out.print("Enter title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter author: ");
                    String author = sc.nextLine();

                    if (type == 1) {
                        items.add(new Book(title, author));
                        System.out.println("New book added.");
                    } else if (type == 2) {
                        items.add(new Magazine(title, author));
                        System.out.println("New magazine added.");
                    } else {
                        System.out.println("Invalid item type.");
                    }
                    break;

                case 0:
                    System.out.println("Exiting system.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 0);
    }
}
