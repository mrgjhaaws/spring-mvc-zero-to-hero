package com.codingco.step08_capstone;

import java.util.List;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;

/** Same methods as before, now backed by a database. */
public class BookService {
    private final JdbcTemplate jdbc;

    public BookService(DataSource dataSource) {
        this.jdbc = new JdbcTemplate(dataSource);
    }

    public List<Book> getBookList() {
        return jdbc.query(
                "SELECT b.id, b.title, a.id AS author_id, a.full_name "
                        + "FROM book b JOIN author a ON a.id = b.author_id ORDER BY b.id",
                (rs, row) -> new Book(rs.getLong("id"), rs.getString("title"),
                        new Author(rs.getLong("author_id"), rs.getString("full_name"))));
    }

    public List<Author> getAuthorList() {
        return jdbc.query("SELECT id, full_name FROM author ORDER BY id",
                (rs, row) -> new Author(rs.getLong("id"), rs.getString("full_name")));
    }

    public Author getAuthorById(Long id) {
        return getAuthorList().stream()
                .filter(a -> a.getAuthorId().equals(id)).findFirst().orElse(null);
    }

    public void createBook(Book book) {
        jdbc.update("INSERT INTO book (title, author_id) VALUES (?, ?)",
                book.getBookTitle().trim(), book.getAuthor().getAuthorId());
    }
}
