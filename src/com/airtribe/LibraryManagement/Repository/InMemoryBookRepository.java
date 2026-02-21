package com.airtribe.LibraryManagement.Repository;

import com.airtribe.LibraryManagement.Entity.Book;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryBookRepository implements BookRepository {

    private Map<Integer, Book> storage = new HashMap<>();

    public void save(Book book){
        if(book == null)
            throw new IllegalArgumentException("Book cannot be null");
        storage.put(book.getId(), book);
    }

    public Book findById(int id){
        return storage.get(id);
    }

    public List<Book> findAll(){
        return new ArrayList<>(storage.values());
    }

    public void delete(int id){
        storage.remove(id);
    }

    @Override
    public List<Book> findByTitle(String title){
        return storage.values()
                .stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .toList();
    }

    @Override
    public List<Book> findByAuthor(String author){
        return storage.values()
                .stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .toList();
    }

    @Override
    public Book findByIsbn(String isbn){
        return storage.values()
                .stream()
                .filter(b -> b.getIsbn().equalsIgnoreCase(isbn))
                .findFirst()
                .orElse(null);
    }

}
