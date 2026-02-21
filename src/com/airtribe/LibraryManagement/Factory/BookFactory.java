package com.airtribe.LibraryManagement.Factory;

import com.airtribe.LibraryManagement.Entity.Book;
import com.airtribe.LibraryManagement.Entity.BookStatus;
import com.airtribe.LibraryManagement.Util.IdGenerator;

public class BookFactory {

    private BookFactory(){}
    public static Book createBook(String title, String author, String isbn, int year){

        int id = IdGenerator.getInstance().nextBookId();

        return new Book(
                id,
                title,
                author,
                isbn,
                year,
                BookStatus.AVAILABLE
        );
    }
}
