package com.airtribe.lms.entity;

import com.airtribe.lms.enums.BookStatus;

public class Book {

    private String id;
    private String title;
    private String author;
    private String isbn;
    private int yearOfPublication;
    private  BookStatus status;

    public Book(String title, String author, String isbn, int yearOfPublication) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.yearOfPublication = yearOfPublication;
        this.status = BookStatus.AVAILABLE;
    }



    public Book(Book book) {        this.id = book.id;
        this.title = book.title;
        this.author = book.author;
        this.isbn = book.isbn;
        this.yearOfPublication = book.yearOfPublication;
        this.status = book.status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getYearOfPublication() {
        return yearOfPublication;
    }

    public void setYearOfPublication(int yearOfPublication) {
        this.yearOfPublication = yearOfPublication;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void setStatus(BookStatus status) {
        this.status = status;
    }
    public void issueBook() {
        this.status = BookStatus.ISSUED;
    }
//public void confirmAppointment() {
//        this.status = AppointmentStatus.CONFIRMED;
//    }

    @Override
    public String toString() {
        return "Book{" +"id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isbn='" + isbn + '\'' +
                ", yearOfPublication=" + yearOfPublication +
                ", status=" + status +
                '}';
    }
}
