package com.airtribe.LibraryManagement.Entity;

import java.util.ArrayList;
import java.util.List;

public class Patron {

    private int id;

    private String name;

    private String email;

    private List <LoanRecord> history = new ArrayList<>();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<LoanRecord> getHistory() {
        return history;
    }

    public Patron(int id, String name, String email, List<LoanRecord> history) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.history = (history == null) ? new ArrayList<>() : history;
    }

    public Patron(){}

    public void addLoanRecord(LoanRecord record){
        if(getActiveLoan(record.getBook()) != null)
            throw new IllegalStateException("Book already borrowed by this patron");

        history.add(record);
    }

    public LoanRecord getActiveLoan(Book book){
        for(LoanRecord record : history){
            if(record.getBook().equals(book) && !record.isReturned())
                return record;
        }
        return null;
    }
}
