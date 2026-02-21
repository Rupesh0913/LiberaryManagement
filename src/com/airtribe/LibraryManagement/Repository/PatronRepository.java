package com.airtribe.LibraryManagement.Repository;

import com.airtribe.LibraryManagement.Entity.Patron;

import java.util.List;

public interface PatronRepository {
    void save(Patron patron);
    Patron findById(int id);
    List<Patron> findAll();
}
