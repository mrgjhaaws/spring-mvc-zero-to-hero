# Step 5: Interface-based controller (legacy style)

You will meet this in old projects. The class implements `org.springframework.web.servlet.mvc.Controller`,
and the **bean name is the URL**:

```xml
<bean name="/list_book.html" class="com.codingco.step05_controller.BookController">
```

- `web.xml` maps `*.html` to `DispatcherServlet`.
- `index.jsp` (welcome file) redirects `/` to `/list_book.html`.
- `ModelAndView("bookList", "bookList", books)` = view name, model key, value.
- `BookService` is injected. The controller never calls `new BookService()`.

## Run
**05 Interface controller**, open http://localhost:8080/ to see a table of two books.

Limit: one class per URL. Step 6 fixes that.

## Exercise
Add a second URL `/count.html` using this style and notice how much you must write.
