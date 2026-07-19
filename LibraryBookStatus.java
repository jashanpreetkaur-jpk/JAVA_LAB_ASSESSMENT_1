package DAY_11;

import java.util.Scanner;

class Book {

    int bookId;
    String title;
    String author;
    boolean available;

    void input(Scanner sc) {

        System.out.print("Enter Book ID: ");
        bookId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        author = sc.nextLine();

        System.out.print("Is Book Available (true/false): ");
        available = sc.nextBoolean();
    }

    void display() {

        System.out.println("\n===== BOOK DETAILS =====");
        System.out.println("Book ID   : " + bookId);
        System.out.println("Title     : " + title);
        System.out.println("Author    : " + author);
        System.out.println("Available : " + available);
    }
}

public class LibraryBookStatus {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Book book = new Book();

        book.input(sc);
        book.display();

        sc.close();
    }
}