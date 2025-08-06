package com.aakash;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title;
    boolean isIssued;

    Book(String title) {
        this.title = title;
        this.isIssued = false;
    }
}

class Library {
    ArrayList<Book> books = new ArrayList<>();

    // Add a new book
    void addBook(String title) {
        books.add(new Book(title));
        System.out.println("Book \"" + title + "\" added to library.");
    }

    // Display available books
    void displayAvailableBooks() {
        boolean found = false;
        System.out.println("\nAvailable books:");
        for (Book book : books) {
            if (!book.isIssued) {
                System.out.println("- " + book.title);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books available right now.");
        }
    }

    // Issue a book
    void issueBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title) && !book.isIssued) {
                book.isIssued = true;
                System.out.println("Book \"" + title + "\" has been issued.");
                return;
            }
        }
        System.out.println("Book \"" + title + "\" is not available.");
    }

    // Return a book
    void returnBook(String title) {
        for (Book book : books) {
            if (book.title.equalsIgnoreCase(title) && book.isIssued) {
                book.isIssued = false;
                System.out.println("Book \"" + title + "\" has been returned.");
                return;
            }
        }
        System.out.println("Book \"" + title + "\" was not issued or doesn't exist.");
    }
}

public class LibrarySystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();
        int choice;

        do {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. Issue Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display Available Books");
            System.out.println("5. Exit");
            System.out.print("Enter your choice (1-5): ");
            choice = sc.nextInt();
            sc.nextLine();  // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter book title to add: ");
                    String titleToAdd = sc.nextLine();
                    library.addBook(titleToAdd);
                    break;

                case 2:
                    System.out.print("Enter book title to issue: ");
                    String titleToIssue = sc.nextLine();
                    library.issueBook(titleToIssue);
                    break;

                case 3:
                    System.out.print("Enter book title to return: ");
                    String titleToReturn = sc.nextLine();
                    library.returnBook(titleToReturn);
                    break;

                case 4:
                    library.displayAvailableBooks();
                    break;

                case 5:
                    System.out.println("Exiting the Library System. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}

