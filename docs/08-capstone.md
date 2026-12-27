# Step 8: Capstone (validation + database)

## Two application contexts

```mermaid
flowchart TD
  R["Root context (ContextLoaderListener, root-context.xml): DataSource, BookService"]
  W["Servlet context (DispatcherServlet, bookstore-servlet.xml): controllers, validator, view resolver"]
  W -->|can see| R
```

The child sees the parent's beans, not the other way round. Scan only web classes in the servlet context.

## Validation
`BookValidator` checks: title present, at most 100 characters, author chosen.
The controller **calls** it, **checks** `BindingResult`, and only then saves.

```java
bookValidator.validate(book, result);
if (result.hasErrors()) return "addBook";
bookService.createBook(book);
```

`BindingResult` must come immediately after the `@ModelAttribute` parameter.

## Run
**08 Capstone**

| Test | Result |
|---|---|
| valid title | redirected to list, new row |
| empty title | form again, *Required field* |
| 101 characters | *Maximum 100 characters* |

Data is in memory, so a restart resets it.

## Final exercises
1. Add delete (use POST, not a GET link).
2. Add an edit form reusing `addBook.jsp`.
3. Add an AOP aspect from step 2 that logs every `BookService` call (in which XML must it go?).
4. Add Spring Security or CSRF protection before any real deployment: these forms have none.
