package com.airtribe.lms.service;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.utils.IdGenerator;
import com.airtribe.lms.utils.Validator;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LoanServiceImpl implements LoanService {
    private Map<String, Loan> loans = new HashMap<>();
    private  BookService bookService;
    private PatronService patronService;
    IdGenerator idGenerator = new IdGenerator();


    public LoanServiceImpl(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
    }




//    @Override
//    public void issueBook(String bookId, String patronId) {
//
//    }

    @Override
    public Loan checkoutBook(String bookId, String patronId) {

       String loanId = idGenerator.generateLoanId();

        Validator.validateBook(bookService.getBookById(bookId));
        Validator.validatePatron(patronService.getPatronById(patronId));



        Loan loan = new Loan(loanId, bookId, patronId, Date., null);
        loans.put(loanId, loan);
        System.out.println("Book checked out successfully: " + loan);


    }

    @Override
    public void returnBook(String loanId) {

    }

    @Override
    public Loan getLoanById(String loanId) {
        return null;
    }

    @Override
    public List<Loan> getAllLoans() {
        return List.of();
    }
}
