# Step 7: Forms and data binding

```mermaid
sequenceDiagram
  Browser->>Controller: GET addBook.html
  Controller-->>Browser: empty form + authorList
  Browser->>Controller: POST author=2, bookTitle=...
  Controller->>Controller: bind fields into Book
  Controller-->>Browser: 302 redirect to list_book.html
  Browser->>Controller: GET list_book.html
```

| Piece | Job |
|---|---|
| `<form:form modelAttribute="book">` | ties the form to the `book` object |
| `@ModelAttribute("authorList")` | fills the dropdown on every request |
| `@InitBinder("book")` | converts the author id to an `Author`; allows only two fields |
| `redirect:` | Post/Redirect/Get, so refresh does not submit twice |

`setAllowedFields` stops a crafted request from setting `bookId` (mass assignment).
`CharacterEncodingFilter` in `web.xml` keeps Hindi and other non-English text intact.

## Run
**07 Forms**, click *Add books*, submit a title.

## Try this
Submit an **empty** title. It is saved. That bug is why step 8 exists.
