# Step 4: Hello World with Spring Web MVC

## Request flow

```mermaid
flowchart TD
  B[Browser] --> D[DispatcherServlet - front controller]
  D --> H[HandlerMapping: which method?]
  D --> C[HomeController]
  C -->|view name + model| D
  D --> V[ViewResolver]
  V --> J[home.jsp]
  J --> B
```

## Files
- `webapps/step04/WEB-INF/web.xml`: registers `DispatcherServlet` for `/`
- `webapps/step04/WEB-INF/bookstore-servlet.xml`: component scan, annotations, view resolver
- `HomeController`: puts `serverTime` in the model, returns `"home"`
- `views/home.jsp`: shows `${serverTime}`

`"home"` becomes `/WEB-INF/views/` + `home` + `.jsp`. Files under `WEB-INF` cannot be opened directly by a browser.

The servlet file is named explicitly with `contextConfigLocation`. Without that, Spring looks for
`WEB-INF/<servlet-name>-servlet.xml`.

## Run
**04 Hello MVC**, open http://localhost:8080/ to see *Hello world!* and the server time.

## Exercise
1. Add `/about` with its own JSP.
2. Accept `?name=Asha` with `@RequestParam` and greet the person safely using `<c:out>`.
