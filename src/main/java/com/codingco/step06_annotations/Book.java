package com.codingco.step06_annotations;

public class Book {
    private Long bookId;
    private String bookTitle;
    private Author author;

    public Book() { }

    public Book(Long bookId, String bookTitle, Author author) {
        this.bookId = bookId;
        this.bookTitle = bookTitle;
        this.author = author;
    }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }
    public Author getAuthor() { return author; }
    public void setAuthor(Author author) { this.author = author; }
}
