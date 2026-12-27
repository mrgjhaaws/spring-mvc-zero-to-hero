package com.codingco.step02_aop;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AopApp {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("step02-beans.xml")) {
            context.getBean("bookService", BookService.class).getAllBooks();
        }
    }
}
