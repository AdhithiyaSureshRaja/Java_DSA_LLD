package LibrarySystemLongCoding;

import java.util.*;

import java.util.*;

// Interface for borrowing
interface Borrowable {
    boolean borrowItem(User user);
    boolean returnItem(User user);
    boolean isBorrowed();
}

// Abstract Library Item
abstract class LibraryItem {
    protected String title;
    protected String author;

    public LibraryItem(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public abstract void displayInfo();
}

// Book Class
class Book extends LibraryItem implements Borrowable {
    private boolean borrowed = false;
    private User borrowedBy;

    public Book(String title, String author) {
        super(title, author);
    }

    public boolean borrowItem(User user) {
        if (!borrowed) {
            borrowed = true;
            borrowedBy = user;
            user.addBorrowedItem(this);
            return true;
        }
        return false;
    }

    public boolean returnItem(User user) {
        if (borrowed && borrowedBy == user) {
            borrowed = false;
            borrowedBy = null;
            user.removeBorrowedItem(this);
            return true;
        }
        return false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void displayInfo() {
        System.out.println("Book: " + title + " by " + author);
    }
}

// Magazine Class
class Magazine extends LibraryItem implements Borrowable {
    private boolean borrowed = false;
    private User borrowedBy;

    public Magazine(String title, String author) {
        super(title, author);
    }

    public boolean borrowItem(User user) {
        if (!borrowed) {
            borrowed = true;
            borrowedBy = user;
            user.addBorrowedItem(this);
            return true;
        }
        return false;
    }

    public boolean returnItem(User user) {
        if (borrowed && borrowedBy == user) {
            borrowed = false;
            borrowedBy = null;
            user.removeBorrowedItem(this);
            return true;
        }
        return false;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void displayInfo() {
        System.out.println("Magazine: " + title + " by " + author);
    }
}

// User Class
class User {
    private String name;
    private List<Borrowable> borrowedItems = new ArrayList<>();

    public User(String name) {
        this.name = name;
    }

    public void addBorrowedItem(Borrowable item) {
        borrowedItems.add(item);
    }

    public void removeBorrowedItem(Borrowable item) {
        borrowedItems.remove(item);
    }

    public void displayBorrowedItems() {
        if (borrowedItems.isEmpty()) {
            System.out.println(name + " has not borrowed any items.");
        } else {
            System.out.println(name + "'s borrowed items:");
            for (Borrowable item : borrowedItems) {
                ((LibraryItem) item).displayInfo();
            }
        }
    }

    public String getName() {
        return name;
    }
}

