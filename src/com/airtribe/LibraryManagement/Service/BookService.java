package com.airtribe.LibraryManagement.Service;

import com.airtribe.LibraryManagement.Entity.Book;
import com.airtribe.LibraryManagement.Repository.BookRepository;

import java.util.List;
import java.util.logging.Logger;

public class BookService {
    private final BookRepository repo;
    private static final Logger log = Logger.getLogger(BookService.class.getName());

    public BookService(BookRepository repo){
        this.repo = repo;
    }

    public void addBook(Book book){
        log.info("Adding book with id: " + book.getId());
        repo.save(book);
    }

    public Book getBook(int id){
        Book book = repo.findById(id);
        if(book == null)
            throw new IllegalArgumentException("Book not found");
        return book;
    }

    public List<Book> getAllBooks(){
        return repo.findAll();
    }

    public void removeBook(int id){
        if(repo.findById(id) == null)
            throw new IllegalArgumentException("Book not found");
        log.info("Removing book id: " + id);
        repo.delete(id);
    }

    public List<Book> searchByTitle(String title){
        return repo.findByTitle(title);
    }

    public List<Book> searchByAuthor(String author){
        return repo.findByAuthor(author);
    }

    public Book searchByIsbn(String isbn){
        Book book = repo.findByIsbn(isbn);

        if(book == null)
            throw new IllegalArgumentException("No book found");

        return book;
    }

    public void updateBook(int id, String title, String author, String isbn, int year){
        log.info("Updating book id: " + id);

        Book book = repo.findById(id);

        if(book == null)
            throw new IllegalArgumentException("Book not found");

        if(title != null && !title.isBlank())
            book.setTitle(title);

        if(author != null && !author.isBlank())
            book.setAuthor(author);

        if(isbn != null && !isbn.isBlank())
            book.setIsbn(isbn);

        if(year > 0)
            book.setPublicationYear(year);
    }
}
