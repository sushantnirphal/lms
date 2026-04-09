package com.airtribe.lms;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.entity.Patron;
import com.airtribe.lms.service.*;

import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        BookService bookService = new BookServiceImpl();
//
//        Book b1 = new Book("Java Basics", "James", "9783161484100", 2020);
//        Book b2 = new Book("Spring Boot", "Max", "9783161484101",2000);
//
//        bookService.addBook(b1);
//        bookService.addBook(b2);
//        System.out.println(bookService.getAllBooks());
//
//        bookService.issueBook("BookId:101");
//        System.out.println(bookService.getBookById("BookId:101"));
//        System.out.println(bookService.getAllBooks());
//        System.out.println(bookService.searchByTitle("Java Basics"));
//        System.out.println(bookService.searchByTitle("Spring Boot"));
//        System.out.println(bookService.searchByAuthor("James"));
//        System.out.println(bookService.searchByAuthor("Max"));
//
//        Book bookToUpdate = bookService.getBookById("BookId:101");
//        bookToUpdate.setTitle("Java Basics Updated");
//        bookToUpdate.setAuthor("James Updated");
//        bookToUpdate.setIsbn("9783161484100");
//        bookToUpdate.setYearOfPublication(2021);
//        bookToUpdate.setStatus(com.airtribe.lms.enums.BookStatus.AVAILABLE);
//        bookService.updateBook(bookToUpdate);
//
//        bookService.removeBook("BookId:102");
//        System.out.println(bookService.getAllBooks());

        BookService bookService = new BookServiceImpl();
        PatronService patronService = new PatronServiceImpl();
        LoanService loanService = new LoanServiceImpl(bookService, patronService);


       Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Add Patron");
            System.out.println("4. View All Patrons");
            System.out.println("5. Checkout Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Available Books");
            System.out.println("8. View Issued Books");
            System.out.println("9. View Patron Loans");
            System.out.println("10. View Active Patron Loans");
            System.out.println("11. Check Book Availability");
            System.out.println("12. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {

                    
                    case 1:
                        System.out.print("Enter title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter author: ");
                        String author = sc.nextLine();

                        System.out.print("Enter ISBN: ");
                        String isbn = sc.nextLine();

                        System.out.print("Enter year: ");
                        int year = sc.nextInt();

                        Book book = new Book(title, author, isbn, year);
                        bookService.addBook(book);
                        break;

                   
                    case 2:
                        System.out.println(bookService.getAllBooks());
                        break;

                 
                    case 3:
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        Patron patron = new Patron(name, email);
                        patronService.registerPatron(patron);
                        break;

                    
                    case 4:
                        System.out.println(patronService.getAllPatrons());
                        break;

                    
                    case 5:

                        System.out.print("Enter Book ID (eg- BookId:101): ");
                        String bookId = sc.nextLine();

                        System.out.print("Enter Patron ID (eg- PatronId:101): ");
                        String patronId = sc.nextLine();



                        System.out.print("Enter days to loan: ");
                        int days = sc.nextInt();

                        Loan loan = loanService.checkoutBook( bookId,patronId, days);
                        System.out.println("Loan Created: " + loan);
                        break;

                    
                    case 6:
                        System.out.print("Enter Loan ID (eg- LoanId:101): ");
                        String loanId = sc.nextLine();

                        loanService.returnBook(loanId);
                        break;

                    
                    case 7:
                        System.out.println(bookService.getAvailableBooks());
                        break;

                    
                    case 8:
                        System.out.println(bookService.getIssuedBooks());
                        break;

                    
                    case 9:
                        System.out.print("Enter Patron ID: ");
                        String pid = sc.nextLine();

                        List<Loan> loans = loanService.getLoanHistory(pid);
                        System.out.println(loans);
                        break;

                    case 10:
                        System.out.print("Enter Patron ID: ");
                        String patronid = sc.nextLine();

                        List<Loan> loanList = loanService.getActiveLoans(patronid);
                        System.out.println(loanList);
                        break;
                    case 11:
                        System.out.print("Enter Book ID: ");
                        String bId = sc.nextLine();

                        boolean available = bookService.isAvailable(bId);
                        System.out.println("Book Availability: " + (available ? "Available" : "Not Available"));
                        break;
                    
                    case 12:
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        }
    }
