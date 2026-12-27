package com.codingco.step06_annotations;

public class Author {
    private final Long authorId;
    private final String authorName;

    public Author(Long authorId, String authorName) {
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
}
