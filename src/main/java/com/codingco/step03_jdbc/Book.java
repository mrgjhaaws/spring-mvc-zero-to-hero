package com.codingco.step03_jdbc;

import java.util.ArrayList;
import java.util.List;

public class Book {
    private final long id;
    private final String title;
    private final List<String> authors = new ArrayList<>();

    public Book(long id, String title) {
        this.id = id;
        this.title = title;
    }

    public long getId() { return id; }
    public String getTitle() { return title; }
    public List<String> getAuthors() { return authors; }
}
