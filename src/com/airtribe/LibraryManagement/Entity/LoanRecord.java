package com.airtribe.LibraryManagement.Entity;

import java.time.LocalDate;

public class LoanRecord {

    private final Book book;

    private final LocalDate loanDate;

    private LocalDate returnDate;

    public Book getBook() {
        return book;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public LoanRecord(Book book) {
        if(book == null)
            throw new IllegalArgumentException("Book cannot be null");

        this.book = book;
        this.loanDate = LocalDate.now();
    }


    public LocalDate getReturnDate() {
        return returnDate;
    }

    public void markReturned() {
        if (this.returnDate != null)
            throw new IllegalStateException("Book already returned");

        this.returnDate = LocalDate.now();
    }


    public LoanRecord(Book book, LocalDate loanDate, LocalDate returnDate) {

        if(book == null)
            throw new IllegalArgumentException("Book cannot be null");

        if(loanDate == null)
            throw new IllegalArgumentException("Loan date cannot be null");

        if(returnDate != null && returnDate.isBefore(loanDate))
            throw new IllegalArgumentException("Return date cannot be before loan date");
        this.book = book;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }
}
