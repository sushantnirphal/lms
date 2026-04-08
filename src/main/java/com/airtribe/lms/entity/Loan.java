package com.airtribe.lms.entity;

import java.time.LocalDateTime;

public class Loan {

    private String loanId;
    private String bookId;
    private String patronId;

    private LocalDateTime issueDate;
    private LocalDateTime dueDate;
    private LocalDateTime returnDate;

    public Loan(String bookId, String patronId, LocalDateTime issueDate, LocalDateTime dueDate) {
        this.bookId = bookId;
        this.patronId = patronId;
        this.issueDate =LocalDateTime.now();
        this.dueDate = LocalDateTime.now().plusDays(14);
    }



    public String getLoanId() {
        return loanId;
    }

    public void setLoanId(String loanId) {
        this.loanId = loanId;
    }

    public String getBookId() {
        return bookId;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public String getPatronId() {
        return patronId;
    }


    public void setPatronId(String patronId) {
        this.patronId = patronId;
    }

    public LocalDateTime getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(LocalDateTime issueDate) {
        this.issueDate = issueDate;
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDateTime dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id='" + loanId + '\'' +
                ", patronId='" + patronId + '\'' +
                ", bookId='" + bookId + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                '}';
    }


}