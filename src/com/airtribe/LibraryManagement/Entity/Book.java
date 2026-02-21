package com.airtribe.LibraryManagement.Entity;

public class Book {
    private final int id;

    private String title;

    private String author;

    private String isbn;

    private int publicationYear;

    private BookStatus status = BookStatus.AVAILABLE;

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        this.publicationYear = publicationYear;
    }

    public BookStatus getStatus() {
        return status;
    }

    public void borrowBook() {
        if(this.status != BookStatus.AVAILABLE)
            throw new IllegalStateException("Book not available for borrowing");

        this.status = BookStatus.BORROWED;
    }

    public void returnBook() {
        if(this.status != BookStatus.BORROWED)
            throw new IllegalStateException("Book was not borrowed");

        this.status = BookStatus.AVAILABLE;
    }

    public void reserveBook() {
        if(this.status != BookStatus.AVAILABLE)
            throw new IllegalStateException("Book cannot be reserved");

        this.status = BookStatus.RESERVED;
    }


    public Book(int id, String title, String author, String isbn, int publicationYear, BookStatus status) {
        if(title == null || title.isEmpty())
            throw new IllegalArgumentException("Title cannot be empty");

        if(author == null || author.isEmpty())
            throw new IllegalArgumentException("Author cannot be empty");

        if(isbn == null || isbn.isEmpty())
            throw new IllegalArgumentException("ISBN cannot be empty");


        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.status = (status == null) ? BookStatus.AVAILABLE : status;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author + " | " + status;
    }

}
