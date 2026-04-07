package com.airtribe.lms.entity;

import java.time.LocalDateTime;
import java.util.Date;

public class Loan {

    private String id;
    private String bookId;
    private String patronId;

    private Date issueDate;
    private Date dueDate;
    private Date returnDate;

    public Loan(String bookId, String patronId, Date issueDate, Date dueDate) {
        this.bookId = bookId;
        this.patronId = patronId;
        this.issueDate = new Date();
        this.dueDate = dueDate;
    }

    public Loan(String bookId, String patronId, LocalDateTime now, Object dueDate) {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "id='" + id + '\'' +
                ", patronId='" + patronId + '\'' +
                ", bookId='" + bookId + '\'' +
                ", issueDate=" + issueDate +
                ", dueDate=" + dueDate +
                ", returnDate=" + returnDate +
                '}';
    }


}