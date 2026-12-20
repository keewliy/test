package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===LIBRARY MANAGEMENT SYSTEM ===");

        Book book1 = new Book("Crime and Punishment", 672, 3000, true);
        Book book2 = new Book("\"Save-yourself\" system for the main villain", 416, 5383, false);
        Book book3 = new Book("Alchemist", 224, 2500, true);
        Book book4 = new Book();

        System.out.println("\nEnter information about book 4:");

        System.out.print("enter title: ");
        String title = scanner.nextLine();

        System.out.print("Enter pages: ");
        int pages = scanner.nextInt();

        System.out.print("Enter price: ");
        double price = scanner.nextDouble();

        book4.setTitle(title);
        book4.setPages(pages);
        book4.setPrice(price);

        System.out.println("\nBook 1 before modification:");
        book1.showInfo();

        book1.setPrice(4500);
        book1.setPages(700);

        System.out.println("\nBook 1 after modification:");
        book1.showInfo();

        System.out.println("\nIs book 2 expensive?");
        System.out.println(book2.isExpensive());

        book2.applyDiscount();

        System.out.println("Book 2 after discount:");
        book2.showInfo();

        Book[] books = {book1, book2, book3, book4};

        System.out.println("\n=== ALL BOOKS ===");

        for (int i = 0; i < books.length; i++) {
            System.out.println("\nBook " + (i + 1));
            books[i].showInfo();
        }

        System.out.println("\nTotal created books: " + Book.getBookCount());
        Reader reader1 = new Reader("Ali", 20, 2);
        Reader reader2 = new Reader();

        System.out.println("\n=== READERS ===");
        reader1.showInfo();

        System.out.println("\nReader 1 can borrow more:");
        System.out.println(reader1.canBorrowMore());
        reader1.borrowBook();
        System.out.println("\nReader 1 after borrowing:");
        reader1.showInfo();

        reader2.setName("Aruzhan");
        reader2.setAge(18);
        reader2.setBorrowedBooks(1);

        System.out.println("\nReader 2:");
        reader2.showInfo();

        System.out.println("Reader 2 name: " + reader2.getName());

        Library library1 = new Library("Central Library", 100, true);
        Library library2 = new Library();

        System.out.println("\n=== LIBRARY ===");

        library1.showInfo();

        System.out.println("\nDoes library have books?");
        System.out.println(library1.hasBooks());

        library1.addBook();

        System.out.println("\nLibrary after adding a book:");
        library1.showInfo();

        library2.setName("City Library");
        library2.setTotalBooks(50);
        library2.setOpen(true);

        System.out.println("Library name: " + library2.getName());
        scanner.close();

        System.out.println("\n=== PROGRAM FINISHED===");


    }
}
