package com.codingco.step08_capstone;

import org.springframework.validation.Errors;
import org.springframework.validation.ValidationUtils;
import org.springframework.validation.Validator;

public class BookValidator implements Validator {
    @Override
    public boolean supports(Class<?> clazz) {
        return Book.class.equals(clazz);
    }

    @Override
    public void validate(Object target, Errors errors) {
        ValidationUtils.rejectIfEmptyOrWhitespace(errors, "bookTitle", "field.required", "Required field");
        ValidationUtils.rejectIfEmpty(errors, "author", "field.required", "Choose an author");
        Book book = (Book) target;
        if (book.getBookTitle() != null && book.getBookTitle().trim().length() > 100) {
            errors.rejectValue("bookTitle", "field.tooLong", "Maximum 100 characters");
        }
    }
}
