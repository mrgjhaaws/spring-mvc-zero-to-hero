package com.codingco.step02_aop;

import java.util.Arrays;
import java.util.List;

/** Business code only. No logging here. */
public class BookServiceImpl implements BookService {
    @Override
    public List<String> getAllBooks() {
        List<String> books = Arrays.asList("Modern Java", "Beginning Groovy", "Beginning Scala");
        books.forEach(title -> System.out.println("Book: " + title));
        return books;
    }
}
