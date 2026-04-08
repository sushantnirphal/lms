package com.airtribe.lms.service;

import com.airtribe.lms.entity.Patron;

import java.util.List;

public interface PatronService {
        void registerPatron(Patron patron);

        Patron getPatronById(String patronId);

        Object updatePatronInfo(Patron patron);

        void deletePatron(String  patronId);

//        void borrowBook(String patronId, String bookId);
//
//        void returnBook(String String, String bookId);
//
//        void reserveBook(String patronId, String bookId);

        List<Patron> getAllPatrons();
}
