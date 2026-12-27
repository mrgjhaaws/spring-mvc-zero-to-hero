package com.codingco.step03_jdbc;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class JdbcApp {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("step03-beans.xml")) {
            for (Book b : context.getBean(BookDao.class).findAllBooks()) {
                System.out.println(b.getId() + " -- " + b.getTitle() + " -- " + b.getAuthors());
            }
        }
    }
}
