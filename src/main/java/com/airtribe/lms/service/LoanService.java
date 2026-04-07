package com.airtribe.lms.service;

import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.exceptions.BookNotFoundException;
import com.airtribe.lms.exceptions.InvalidDataException;

import java.util.List;

public interface LoanService {



    Loan checkoutBook(String bookId, String patronId);

    void returnBook(String loanId);

    Loan getLoanById(String loanId);

    List<Loan> getAllLoans();

}
