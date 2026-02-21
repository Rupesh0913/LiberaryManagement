package com.airtribe.LibraryManagement.Service;

import com.airtribe.LibraryManagement.Entity.Book;
import com.airtribe.LibraryManagement.Entity.LoanRecord;
import com.airtribe.LibraryManagement.Entity.Patron;
import com.airtribe.LibraryManagement.Repository.BookRepository;
import com.airtribe.LibraryManagement.Repository.PatronRepository;

import java.util.logging.Logger;

public class LendingService {
    private final BookRepository bookRepo;
    private final PatronRepository patronRepo;
    private static final Logger log = Logger.getLogger(BookService.class.getName());

    public LendingService(BookRepository bookRepo, PatronRepository patronRepo){
        this.bookRepo = bookRepo;
        this.patronRepo = patronRepo;
    }

    public void checkoutBook(int bookId, int patronId){

        log.info("Checkout request → Book:" + bookId + " Patron:" + patronId);
        Book book = bookRepo.findById(bookId);

        if(book == null)
            throw new IllegalArgumentException("Book not found");

        Patron patron = patronRepo.findById(patronId);

        if(patron == null)
            throw new IllegalArgumentException("Patron not found");

        book.borrowBook();

        LoanRecord record = new LoanRecord(book);

        patron.addLoanRecord(record);
        log.info("Book borrowed successfully");

    }

    public void returnBook(int bookId, int patronId){

        log.info("Return request → Book:" + bookId + " Patron:" + patronId);
        Book book = bookRepo.findById(bookId);
        if(book == null) {
            log.warning("Book not found id: " + bookId);
            throw new IllegalArgumentException("Book not found");
        }

        Patron patron = patronRepo.findById(patronId);
        if(patron == null) {
            log.warning("Patron not found id: " + patronId);
            throw new IllegalArgumentException("Patron not found");
        }

        LoanRecord record = patron.getActiveLoan(book);

        if(record == null)
            throw new IllegalStateException("This patron did not borrow this book");

        book.returnBook();
        record.markReturned();

    }
}
