package com.airtribe.lms.utils;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.entity.Patron;
import com.airtribe.lms.entity.Reservation;
import com.airtribe.lms.enums.BookStatus;
import com.airtribe.lms.exceptions.BookUnavailableException;
import com.airtribe.lms.exceptions.InvalidDataException;

import java.time.Year;

public class Validator {
    public static void validateBook(Book book) {
        if (book.getTitle() == null || book.getTitle().isEmpty()) {
            throw new InvalidDataException("Title cannot be empty");
        }

        if (!book.getIsbn().matches("\\d{13}")) {
            throw new InvalidDataException("Invalid ISBN");
        }

        if (book.getYearOfPublication() > Year.now().getValue()) {
            throw new InvalidDataException("Invalid year");
        }

        if (book.getStatus() == BookStatus.ISSUED) {
            throw new BookUnavailableException("Book already issued");
        }

    }

    public static void validatePatron(Patron patron){

        if (patron.getId() == null || patron.getId().isEmpty()) {
            throw new InvalidDataException("Patron ID cannot be empty");
        }

        if(patron.getName()== null || patron.getName().isEmpty()){
            throw  new InvalidDataException("Patron Name can not be empty");
        }
        if (patron.getEmail() != null && !patron.getEmail().isEmpty()) {
            throw new InvalidDataException("Email cannot be empty");
        }


    }


    public static void validateLoan(Loan loan){

        if(loan.getBookId() == null || loan.getBookId().isEmpty()){
            throw new InvalidDataException("Book ID cannot be empty");
        }

    }

    public static void validateReservations(Reservation reservation){

    }


}
