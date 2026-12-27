CREATE TABLE author (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL
);
CREATE TABLE book (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    title     VARCHAR(100) NOT NULL,
    author_id BIGINT NOT NULL REFERENCES author(id)
);
INSERT INTO author (full_name) VALUES ('Vishal Layka');
INSERT INTO author (full_name) VALUES ('Christopher Judd');
INSERT INTO book (title, author_id) VALUES ('Beginning Groovy, Grails and Griffon', 1);
INSERT INTO book (title, author_id) VALUES ('Modern Java Web Development', 1);
