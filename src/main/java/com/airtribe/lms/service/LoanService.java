package com.airtribe.lms.service;

import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.exceptions.BookNotFoundException;
import com.airtribe.lms.exceptions.BookUnavailableException;
import com.airtribe.lms.exceptions.InvalidDataException;

import java.util.List;

public interface LoanService {



    Loan checkoutBook(String bookId, String patronId,int daysToLoan) throws BookNotFoundException, BookUnavailableException, InvalidDataException;

    void returnBook(String loanId) throws InvalidDataException;

    List<Loan> getActiveLoans(String patronId) throws InvalidDataException;

//    Loan getLoanById(String loanId);

    List<Loan> getLoanHistory(String patronId)  throws InvalidDataException;

    boolean isOverdue(String loanId) throws InvalidDataException;




}
