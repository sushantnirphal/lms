package com.airtribe.lms.service;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.exceptions.BookNotFoundException;
import com.airtribe.lms.exceptions.BookUnavailableException;
import com.airtribe.lms.utils.IdGenerator;
import com.airtribe.lms.enums.BookStatus;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.airtribe.lms.utils.Validator.validateBook;

public class BookServiceImpl implements BookService {
    IdGenerator idGenerator = new IdGenerator();
    private Map<String, Book> books = new HashMap<>();
//    String bookId = idGenerator.generateBookId();


    @Override
    public void addBook(Book book) {
        String bookId = idGenerator.generateBookId();
        book.setId(bookId);
        validateBook(book);
        
        if(books.containsKey(book.getId())){
            throw new RuntimeException("Book with this ID already exists");
        }
        books.put(book.getId(),new Book(book));
        System.out.println("Book added successfully: " + book);
    }

    @Override
    public void removeBook(String bookId) throws BookNotFoundException {
        if(!books.containsKey(bookId)){
           throw new BookNotFoundException("Book with this ID does not exist");
        }
        books.remove(bookId);
        System.out.println("Book removed successfully: " + bookId);
    }

    @Override
    public Book getBookById(String bookId) throws BookNotFoundException {
        if(!books.containsKey(bookId)){
            throw new BookNotFoundException("Book with this ID does not exist");
        }
        return books.get(bookId);

    }

    @Override
    public List<Book> getAllBooks() {
        
        return new ArrayList<>(books.values());
    }

    @Override
    public List<Book> searchByTitle(String title) throws BookNotFoundException {
        List<Book> result = new ArrayList<>();
        for(Book book : books.values()) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                result.add(book);
            }
        }
        
        if(result.isEmpty()){
            throw new BookNotFoundException("Book with this title does not exist");
        }
        
        return result;
    }

    @Override
    public List<Book> searchByAuthor(String author) throws BookUnavailableException {
        List<Book> result = new ArrayList<>();
        for(Book book : books.values()){
            if(book.getAuthor().equalsIgnoreCase(author)){
                result.add(book);
            }
        }
        
        if (result.isEmpty()){
            throw new BookUnavailableException("Book with this author is not available");
        }
        
        return result;
    }

    @Override
    public Object updateBook(Book book) {
        validateBook(book);

        if(!books.containsKey(book.getId())){
            throw new BookNotFoundException("Book with this ID does not exist");
        }
        books.put(book.getId(), book);
        System.out.println("Book updated successfully: " + book);

        return books;
    }

    @Override
    public void issueBook(String bookId) {
        if(!books.containsKey(bookId)){
            throw new BookNotFoundException("Book with this ID does not exist");
        }
        Book book = books.get(bookId);
        if(book.getStatus() == BookStatus.ISSUED){
            throw new BookUnavailableException("Book is already issued");
        }
        book.setStatus(BookStatus.ISSUED);
        System.out.println("Book issued successfully: " + book);
    }

    @Override
    public void returnBook(String bookId) {
        if(!books.containsKey(bookId)){
            throw new BookNotFoundException("Book with this ID does not exist");
        }
        Book book = books.get(bookId);
        if(book.getStatus() == BookStatus.AVAILABLE){
            throw new BookUnavailableException("Book is not issued");
        }
        book.setStatus(BookStatus.AVAILABLE);
        System.out.println("Book returned successfully: " + book);

    }
}
