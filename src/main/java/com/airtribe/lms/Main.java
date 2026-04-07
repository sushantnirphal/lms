package com.airtribe.lms;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.service.BookService;
import com.airtribe.lms.service.BookServiceImpl;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        BookService bookService = new BookServiceImpl();

        Book b1 = new Book("Java Basics", "James", "9783161484100", 2020);
        Book b2 = new Book("Spring Boot", "Max", "9783161484101",2000);

        bookService.addBook(b1);
        bookService.addBook(b2);
        System.out.println(bookService.getAllBooks());

        bookService.issueBook("BookId:101");
        System.out.println(bookService.getBookById("BookId:101"));
        System.out.println(bookService.getAllBooks());
        System.out.println(bookService.searchByTitle("Java Basics"));
        System.out.println(bookService.searchByTitle("Spring Boot"));
        System.out.println(bookService.searchByAuthor("James"));
        System.out.println(bookService.searchByAuthor("Max"));

        Book bookToUpdate = bookService.getBookById("BookId:101");
        bookToUpdate.setTitle("Java Basics Updated");
        bookToUpdate.setAuthor("James Updated");
        bookToUpdate.setIsbn("9783161484100");
        bookToUpdate.setYearOfPublication(2021);
        bookToUpdate.setStatus(com.airtribe.lms.enums.BookStatus.AVAILABLE);
        bookService.updateBook(bookToUpdate);

        bookService.removeBook("BookId:102");
        System.out.println(bookService.getAllBooks());


        }
    }
