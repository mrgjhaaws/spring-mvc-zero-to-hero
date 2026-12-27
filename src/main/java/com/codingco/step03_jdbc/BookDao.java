package com.codingco.step03_jdbc;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.ArrayList;
import javax.sql.DataSource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

public class BookDao {
    private final JdbcTemplate jdbc;

    public BookDao(DataSource dataSource) {
        this.jdbc = new JdbcTemplate(dataSource);
    }

    /** One-to-many join: read ALL rows, then group them by book id. */
    public List<Book> findAllBooks() {
        String sql = "SELECT b.id, b.title, a.full_name "
                   + "FROM book b JOIN author a ON a.book_id = b.id "
                   + "ORDER BY b.id, a.id";
        ResultSetExtractor<List<Book>> extractor = rs -> {
            Map<Long, Book> books = new LinkedHashMap<>();
            while (rs.next()) {
                long id = rs.getLong("id");
                Book book = books.get(id);
                if (book == null) {
                    book = new Book(id, rs.getString("title"));
                    books.put(id, book);
                }
                book.getAuthors().add(rs.getString("full_name"));
            }
            return new ArrayList<>(books.values());
        };
        return jdbc.query(sql, extractor);
    }
}
