package com.airtribe.LibraryManagement.Service;

import com.airtribe.LibraryManagement.Entity.Patron;
import com.airtribe.LibraryManagement.Repository.PatronRepository;

import java.util.logging.Logger;

public class PatronService {

    private final PatronRepository repo;
    private static final Logger log = Logger.getLogger(BookService.class.getName());
    public PatronService(PatronRepository repo) {
        this.repo = repo;
    }

    public void addPatron(Patron patron) {

        if(repo.findById(patron.getId()) != null)
            throw new IllegalArgumentException("Patron with this ID already exists");
        log.info("Adding patron id: " + patron.getId());
        repo.save(patron);
    }

    public Patron getPatron(int id) {
        Patron patron = repo.findById(id);
        if (patron == null) {
            log.warning("Patron not found: " + id);
            throw new IllegalArgumentException("Patron not found");
        }
        return patron;
    }

    public java.util.List<Patron> getAllPatrons() {
        return repo.findAll();
    }

    public void updatePatron(int id, String name, String email){

        Patron patron = repo.findById(id);

        if(patron == null)
            throw new IllegalArgumentException("Patron not found");

        if(name != null && !name.isBlank())
            patron.setName(name);

        if(email != null && !email.isBlank())
            patron.setEmail(email);
    }


}
