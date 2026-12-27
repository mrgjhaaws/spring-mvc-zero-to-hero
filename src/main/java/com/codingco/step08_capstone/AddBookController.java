package com.codingco.step08_capstone;

import java.beans.PropertyEditorSupport;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/addBook.html")
public class AddBookController {
    private final BookService bookService;
    private final BookValidator bookValidator;

    @Autowired
    public AddBookController(BookService bookService, BookValidator bookValidator) {
        this.bookService = bookService;
        this.bookValidator = bookValidator;
    }

    /** Turns the submitted author id (text) into an Author object. */
    @InitBinder("book")
    public void initBinder(WebDataBinder binder) {
        binder.setAllowedFields("bookTitle", "author");
        binder.registerCustomEditor(Author.class, new PropertyEditorSupport() {
            @Override
            public void setAsText(String text) {
                setValue(bookService.getAuthorById(Long.valueOf(text)));
            }

            @Override
            public String getAsText() {
                Author a = (Author) getValue();
                return a == null ? "" : String.valueOf(a.getAuthorId());
            }
        });
    }

    @ModelAttribute("authorList")
    public List<Author> authorList() {
        return bookService.getAuthorList();
    }

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("book", new Book());
        return "addBook";
    }

    @PostMapping
    public String submit(@ModelAttribute("book") Book book, BindingResult result) {
        bookValidator.validate(book, result);
        if (result.hasErrors()) {
            return "addBook";              // show the form again
        }
        bookService.createBook(book);      // save only valid data, once
        return "redirect:/list_book.html"; // Post/Redirect/Get
    }
}
