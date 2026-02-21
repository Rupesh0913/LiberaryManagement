package com.airtribe.LibraryManagement.Repository;

import com.airtribe.LibraryManagement.Entity.Book;
import java.util.List;

public interface BookRepository {
    void save(Book book);
    Book findById(int id);
    List<Book> findAll();
    void delete(int id);
    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String author);
    Book findByIsbn(String isbn);
}
