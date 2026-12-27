package com.codingco.step06_annotations;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/list_book.html")
    public String list(Model model) {
        model.addAttribute("bookList", bookService.getBookList());
        return "bookList";
    }
}
