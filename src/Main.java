import com.airtribe.LibraryManagement.Entity.Book;
import com.airtribe.LibraryManagement.Entity.Patron;
import com.airtribe.LibraryManagement.Factory.BookFactory;
import com.airtribe.LibraryManagement.Repository.BookRepository;
import com.airtribe.LibraryManagement.Repository.InMemoryBookRepository;
import com.airtribe.LibraryManagement.Repository.InMemoryPatronRepository;
import com.airtribe.LibraryManagement.Repository.PatronRepository;
import com.airtribe.LibraryManagement.Service.BookService;
import com.airtribe.LibraryManagement.Service.LendingService;
import com.airtribe.LibraryManagement.Service.PatronService;
import com.airtribe.LibraryManagement.Util.IdGenerator;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    private static int readInt(){
        while(!sc.hasNextInt()){
            System.out.println("Please enter a valid number:");
            sc.next();
        }
        return sc.nextInt();
    }
    public static void main(String[] args) {
        BookRepository bookRepo = new InMemoryBookRepository();
        PatronRepository patronRepo = new InMemoryPatronRepository();

        BookService bookService = new BookService(bookRepo);
        PatronService patronService = new PatronService(patronRepo);
        LendingService lendingService = new LendingService(bookRepo, patronRepo);

        while (true) {
            System.out.println("\n====== LIBRARY DASHBOARD ======");
            System.out.println("1. Book Operations");
            System.out.println("2. Patron Operations");
            System.out.println("3. Lending Operations");
            System.out.println("4. Exit");
            System.out.print("Select Option: ");

            int choice =readInt();

            switch (choice) {
                case 1 -> bookMenu(bookService);
                case 2 -> patronMenu(patronService);
                case 3 -> lendingMenu(lendingService);
                case 4 -> {
                    System.out.println("Exiting system...");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ================= BOOK MENU =================

    private static void bookMenu(BookService bookService) {
        while (true) {
            System.out.println("\n--- Book Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Remove Book");
            System.out.println("4. Search a book");
            System.out.println("5. Update Book");
            System.out.println("6. Back");

            int choice =readInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        sc.nextLine();

                        System.out.print("Title: ");
                        String title = sc.nextLine();

                        System.out.print("Author: ");
                        String author = sc.nextLine();

                        System.out.print("ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Year: ");
                        int year = sc.nextInt();

                        bookService.addBook(BookFactory.createBook(title, author, isbn, year));
                        System.out.println("Book Added!");
                    }
                    case 2 -> bookService.getAllBooks().forEach(System.out::println);

                    case 3 -> {
                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        bookService.removeBook(id);
                        System.out.println("Book removed.");
                    }
                    case 4 -> {
                        System.out.println("Search by:");
                        System.out.println("1 Title");
                        System.out.println("2 Author");
                        System.out.println("3 ISBN");

                        int type = readInt();
                        sc.nextLine();

                        switch(type){

                            case 1 -> {
                                System.out.print("Enter title: ");
                                String title = sc.nextLine();
                                bookService.searchByTitle(title)
                                        .forEach(System.out::println);
                            }

                            case 2 -> {
                                System.out.print("Enter author: ");
                                String author = sc.nextLine();
                                bookService.searchByAuthor(author)
                                        .forEach(System.out::println);
                            }

                            case 3 -> {
                                System.out.print("Enter ISBN: ");
                                String isbn = sc.nextLine();
                                System.out.println(bookService.searchByIsbn(isbn));
                            }

                            default -> System.out.println("Invalid choice");
                        }
                    }
                    case 5 -> {

                        System.out.print("Enter Book ID: ");
                        int id = readInt();
                        sc.nextLine();

                        System.out.print("New Title (press enter to skip): ");
                        String title = sc.nextLine();

                        System.out.print("New Author (press enter to skip): ");
                        String author = sc.nextLine();

                        System.out.print("New ISBN (press enter to skip): ");
                        String isbn = sc.nextLine();

                        System.out.print("New Year (0 to skip): ");
                        int year = readInt();

                        bookService.updateBook(id, title, author, isbn, year);

                        System.out.println("Book updated successfully.");
                    }
                    case 6 -> { return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + (e.getMessage() != null ? e.getMessage() : "Invalid input"));
            }
        }
    }

    // ================= PATRON MENU =================

    private static void patronMenu(PatronService patronService) {
        while (true) {
            System.out.println("\n--- Patron Menu ---");
            System.out.println("1. Add Patron");
            System.out.println("2. View All Patrons");
            System.out.println("3. Update Patron");
            System.out.println("4. Back");

            int choice = readInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {

                        int id = IdGenerator.getInstance().nextPatronId();
                        System.out.println("Generated Patron ID: " + id);

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        patronService.addPatron(new Patron(id, name, email, null));
                        System.out.println("Patron added!");
                    }
                    case 2 -> patronService.getAllPatrons()
                            .forEach(p -> System.out.println(p.getId() + " - " + p.getName()));

                    case 3 -> {

                        System.out.print("Enter Patron ID: ");
                        int id = readInt();
                        sc.nextLine();

                        System.out.print("New Name (enter to skip): ");
                        String name = sc.nextLine();

                        System.out.print("New Email (enter to skip): ");
                        String email = sc.nextLine();

                        patronService.updatePatron(id, name, email);

                        System.out.println("Patron updated successfully.");
                    }
                    case 4 -> { return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + (e.getMessage() != null ? e.getMessage() : "Invalid input"));
            }
        }
    }

    // ================= LENDING MENU =================

    private static void lendingMenu(LendingService lendingService) {
        while (true) {
            System.out.println("\n--- Lending Menu ---");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. Back");

            int choice =readInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Book ID: ");
                        int bookId = sc.nextInt();

                        System.out.print("Patron ID: ");
                        int patronId = sc.nextInt();

                        lendingService.checkoutBook(bookId, patronId);
                        System.out.println("Book Borrowed!");
                    }

                    case 2 -> {
                        System.out.print("Book ID: ");
                        int bookId = sc.nextInt();

                        System.out.print("Patron ID: ");
                        int patronId = sc.nextInt();

                        lendingService.returnBook(bookId, patronId);
                        System.out.println("Book Returned!");
                    }

                    case 3 -> { return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (Exception e){
                System.out.println("ERROR: " + (e.getMessage() != null ? e.getMessage() : "Invalid input"));
            }
        }
    }
}