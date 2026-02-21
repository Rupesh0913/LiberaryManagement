package com.airtribe.LibraryManagement.Repository;

import com.airtribe.LibraryManagement.Entity.Book;
import com.airtribe.LibraryManagement.Entity.Patron;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryPatronRepository implements PatronRepository {

    private Map<Integer, Patron> storage = new HashMap<>();
    @Override
    public void save(Patron patron) {
        if (patron == null)
            throw new IllegalArgumentException("Patron cannot be null");

        storage.put(patron.getId(), patron);

    }

    @Override
    public Patron findById(int id) {
        return storage.get(id);
    }

    @Override
    public List<Patron> findAll() {
        return new ArrayList<>(storage.values());
    }
}
