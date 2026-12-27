# Step 3: JdbcTemplate

Plain JDBC needs you to open, prepare, loop, catch and close. `JdbcTemplate` does that; you write SQL and mapping.

## Database
In-memory **H2**, created from `schema.sql` and `data.sql` at startup. Nothing to install. Data resets on each run.

## RowMapper vs ResultSetExtractor
| | RowMapper | ResultSetExtractor |
|---|---|---|
| Called | once per row | once for the whole result |
| Good for | one row = one object | joins: many rows = one object |

A book with two authors gives two rows. `BookDao` groups them by book id.

## Run
**03 JdbcTemplate**:
```
1 -- Modern Java Web Development -- [Vishal Layka]
2 -- Beginning Groovy, Grails and Griffon -- [Vishal Layka, Christopher Judd]
```

## Try MySQL
Add the `com.mysql:mysql-connector-j` dependency, replace `<jdbc:embedded-database>` with a
`DriverManagerDataSource` bean (driver `com.mysql.cj.jdbc.Driver`, your URL, user, password),
and run the two SQL scripts in MySQL first (`AUTO_INCREMENT` works there). Keep passwords out of Git.
This variant is not tested here.

## Exercise
1. Add `findByTitle(String word)` using a `?` parameter.
2. Show books with no author too (which join?).
