package com.airtribe.lms.service;

import com.airtribe.lms.entity.Book;
import com.airtribe.lms.entity.Loan;
import com.airtribe.lms.entity.Patron;
import com.airtribe.lms.exceptions.InvalidDataException;
import com.airtribe.lms.utils.IdGenerator;
import com.airtribe.lms.utils.Validator;

import java.time.LocalDateTime;
import java.util.*;

import static java.util.Date.*;

public class PatronServiceImpl implements PatronService {

    private Map<String, Patron> patron= new HashMap<>();
    private Map<String, Loan> loans = new HashMap<>();

    IdGenerator idGenerator = new IdGenerator();

    @Override
    public void registerPatron(Patron patron) {
        String patronId = idGenerator.generatePatronId();
        patron.setId(patronId);
        Validator.validatePatron(patron);

        if(this.patron.containsKey(patron.getId())){
            throw new RuntimeException("Patron with this ID already exists");
        }
        this.patron.put(patron.getId(),new Patron(patron));
        System.out.println("Patron registered successfully: " + patron);
    }

    @Override
    public Patron getPatronById(String patronId) {
        if(!patron.containsKey(patronId)){
            throw new RuntimeException("Patron with this ID does not exist");
        }

        return patron.get(patronId);

    }

    @Override
    public Object updatePatronInfo(Patron patron) {
        if(!this.patron.containsKey(patron.getId())){
            throw new RuntimeException("Patron with this ID does not exist");
        }
        Validator.validatePatron(patron);
        this.patron.put(patron.getId(),new Patron(patron));
        System.out.println("Patron updated successfully: " + patron);
        return patron;

    }

    @Override
    public void deletePatron(String patronId) {

        if(!patron.containsKey(patronId)){
            throw new RuntimeException("Patron with this ID does not exist");
        }

        patron.remove(patronId);
        System.out.println("Patron deleted successfully: " + patronId);

    }

//    @Override
//    public void borrowBook(String patronId, String bookId) {
//
//        if(!patron.containsKey(patronId)){
//            throw new RuntimeException("Patron with this ID does not exist");
//        }
//
//        Patron patron1 = patron.get(patronId);
//
//        Loan loan = new Loan(bookId , patronId, LocalDateTime.now(), null);
//        String loanId = idGenerator.generateLoanId();
//        loan.setLoanId(loanId);
//        loans.put(loanId, loan);
//        patron1.addToLoanHistory(loan);
//        System.out.println("Book borrowed successfully: " + bookId + " by Patron: "+ patron1.getName());
//
//    }
//
//    @Override
//    public void returnBook(String patronId, String bookId) throws InvalidDataException {
//            if(!patron.containsKey(patronId)){
//                throw new InvalidDataException("Patron with this ID does not exist");
//            }
//
//            Patron patron1 = patron.get(patronId);
//            Loan activeLoan = null;
//
//            for(Loan loan : patron1.getLoanHistory()){
//                if(loan.getBookId().equals(bookId) && loan.getPatronId().equals(patronId)){
//                    activeLoan = loan;
//                    break;
//                }
//            }
//
//            if(activeLoan == null){
//                throw new InvalidDataException("No active loan found for this book and patron");
//            }
//
//            activeLoan.setReturnDate(LocalDateTime.now());
//            System.out.println("Book returned successfully: " + bookId + " by Patron: "+ patron1.getName());
//
//
//    }
//
//    @Override
//    public void reserveBook(String patronId, String bookId) {
//
//    }

    @Override
    public List<Patron> getAllPatrons() {
        return new ArrayList<>(patron.values());
    }



}
