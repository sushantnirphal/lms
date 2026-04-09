package com.airtribe.lms.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Patron {
    private String id;
    private String name ;
    private String email;
    private LocalDateTime registrationDate;
    private List<String> loanHistory = new ArrayList<>();

    public Patron() {
    }

    public Patron( String name,String email, List<String> loanHistory, LocalDateTime registrationDate) {
        this.name = name;
        this.email=email;
        this.registrationDate = LocalDateTime.now();
        this.loanHistory = loanHistory;
    }

    public Patron(Patron patron) {
        this.id = patron.getId();
        this.name = patron.getName();
        this.email = patron.getEmail();
        this.registrationDate = patron.getRegistrationDate();

    }

    public Patron(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Loan> getLoanHistory() {
        return new ArrayList<Loan>();
    }
    public void addToLoanHistory(String loan) {
        this.loanHistory.add(String.valueOf(loan));
    }


    @Override
    public String toString() {
        return "Patron{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", registrationDate=" + registrationDate +
                ", borrowedBook=" + loanHistory +
                '}';
    }
}
