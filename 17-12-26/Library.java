
class Book {

    // Static variable
    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Management System is Ready!");
        System.out.println("-----------------------------------");
    }

    // Instance variables
    String ISBN;
    String title;
    String author;

    // Constructor
    Book(String ISBN, String title, String author) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;

        totalBooks++;

        System.out.println("New Book Added Successfully!");
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + ISBN);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("-------------------------");
    }

    // Static method
    static void displayTotalBooks() {
        System.out.println("Total Books Available: " + totalBooks);
    }
}

public class Library {
    public static void main(String[] args) {

        // Creating multiple book objects
        Book b1 = new Book("ISBN101", "Java Programming", "James Gosling");
        Book b2 = new Book("ISBN102", "Python Basics", "Guido van Rossum");
        Book b3 = new Book("ISBN103", "Clean Code", "Robert Martin");

        System.out.println("\n===== BOOK DETAILS =====");

        b1.display();
        b2.display();
        b3.display();

        // Accessing total count without object
        System.out.println("\n===== LIBRARY INFORMATION =====");

        Book.displayTotalBooks();
    }
}
