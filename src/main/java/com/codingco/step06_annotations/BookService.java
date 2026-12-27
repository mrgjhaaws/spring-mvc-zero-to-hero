package com.codingco.step06_annotations;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/** In-memory data. Spring creates one instance and injects it. */
public class BookService {
    private final List<Author> authors = Arrays.asList(
            new Author(1L, "Vishal Layka"), new Author(2L, "Christopher Judd"));
    private final List<Book> books = new CopyOnWriteArrayList<>();

    public BookService() {
        books.add(new Book(1L, "Beginning Groovy, Grails and Griffon", authors.get(0)));
        books.add(new Book(2L, "Modern Java Web Development", authors.get(0)));
    }

    public List<Book> getBookList() { return new ArrayList<>(books); }

    public List<Author> getAuthorList() { return authors; }

    public Author getAuthorById(Long id) {
        return authors.stream().filter(a -> a.getAuthorId().equals(id)).findFirst().orElse(null);
    }

    public synchronized void createBook(Book book) {
        book.setBookId(books.size() + 1L);
        books.add(book);
    }
}
