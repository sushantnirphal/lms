package com.airtribe.lms.service;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.entity.Patron;
import com.airtribe.lms.enums.BookStatus;
import com.airtribe.lms.exceptions.InvalidDataException;
import com.airtribe.lms.utils.IdGenerator;
import com.airtribe.lms.utils.Validator;

import java.time.LocalDateTime;
import java.util.*;

public class LoanServiceImpl implements LoanService {
    private Map<String, Loan> loans = new HashMap<>();
    private  BookService bookService;
    private PatronService patronService;
    IdGenerator idGenerator = new IdGenerator();


    public LoanServiceImpl(BookService bookService, PatronService patronService) {
        this.bookService = bookService;
        this.patronService = patronService;
    }




    @Override
    public Loan checkoutBook(String bookId, String patronId, int daysToLoan) throws InvalidDataException {

       String loanId = idGenerator.generateLoanId();

       Book book = bookService.getBookById(bookId);
       Patron patron = patronService.getPatronById(patronId);

        Validator.validateBook(bookService.getBookById(bookId));
        Validator.validatePatron(patronService.getPatronById(patronId));



        Loan loan = new Loan(bookId, patronId, LocalDateTime.now(), LocalDateTime.now().plusDays(14));
        loan.setLoanId(loanId);


        book.setStatus(BookStatus.ISSUED);
        patron.addToLoanHistory(loan.getLoanId());


        loans.put(loanId, loan);
        System.out.println("Book checked out successfully: " + loan);

        return loan;

    }

//    @Override
//    public void returnBook(String loanId) {
//
//        Loan loan = loans.get(loanId);
//        if(loan == null){
//            throw new RuntimeException("Loan with this ID does not exist");
//        }
//
//        Book book = bookService.getBookById(loan.getBookId());
//        book.setStatus(BookStatus.AVAILABLE);
//
//        loan.setReturnDate(LocalDateTime.now());
//        System.out.println("Book returned successfully: " + loan);
//        loans.put(loanId, loan);
//
//        Patron patron = patronService.getPatronById(loan.getPatronId());
//        patron.addToLoanHistory(loan.getLoanId());
//
//        patronService.updatePatronInfo(patron);
//
//        bookService.addBook(book);
//
//        loans.remove(loanId);
//    }

    @Override
    public void returnBook(String loanId) {

        Loan loan = loans.get(loanId);

        if (loan == null) {
            throw new RuntimeException("Loan with this ID does not exist");
        }


        if (loan.getReturnDate() != null) {
            throw new RuntimeException("Book already returned");
        }


        loan.setReturnDate(LocalDateTime.now());

        Book book = bookService.getBookById(loan.getBookId());
        book.setStatus(BookStatus.AVAILABLE);

        System.out.println("Book returned successfully: " + loan);
    }

    @Override
    public List<Loan> getActiveLoans(String patronId) throws InvalidDataException {
            if(patronId==null){
                throw new InvalidDataException("Patron ID cannot be null");
            }

            List<Loan>  result = new ArrayList<>();

            for(Loan loan: loans.values()){
                if(loan.getPatronId().equals(patronId) && loan.getReturnDate() == null){
                    result.add(loan);
                }

                if(result.isEmpty()){
                    throw new InvalidDataException("No active loans found for this patron");
                }
            }


        return result;
    }



    @Override
    public List<Loan> getLoanHistory(String patronId) throws InvalidDataException {

        if(patronId==null){
            throw new InvalidDataException("Patron ID cannot be null");
        }

         List<Loan> result = new ArrayList<>();

         for(Loan loan:loans.values()){
             if(loan.getPatronId().equals(patronId)){
                 result.add(loan);
             }
         }

         if(result.isEmpty()){
             throw new InvalidDataException("No loan history found for this patron");
         }

        return result;
    }

    @Override
    public boolean isOverdue(String loanId) throws InvalidDataException {


            Loan loan = loans.get(loanId);
            if(loan == null){
                throw new InvalidDataException("Loan with this ID does not exist");
            }

            if(loan.getReturnDate() == null && loan.getDueDate().isBefore(LocalDateTime.now())){
                return true;
            }

        return false;
    }


}
