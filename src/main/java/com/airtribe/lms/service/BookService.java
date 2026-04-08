package com.airtribe.lms.service;

import com.airtribe.lms.entity.Book;

import java.util.List;

public interface BookService {

    void addBook(Book book);

    void removeBook(String bookId);

    Book getBookById(String bookId);

    List<Book> getAllBooks();

    List<Book> searchByTitle(String title);

    List<Book> searchByAuthor(String author);

    Object updateBook(Book book);



    boolean isAvailable(String bookId);

    List<Book> getAvailableBooks();

    List<Book> getIssuedBooks();


}
