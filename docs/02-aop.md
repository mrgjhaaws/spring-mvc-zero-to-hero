# Step 2: Aspect-Oriented Programming

Logging, security and transactions are needed in many classes. AOP puts them in one place (an **aspect**)
and Spring wraps your bean with a proxy that runs it.

```mermaid
sequenceDiagram
  Caller->>Proxy: getAllBooks()
  Proxy->>LoggingAspect: logBefore()
  Proxy->>BookServiceImpl: getAllBooks()
  Proxy->>LoggingAspect: logAfter()
  Proxy-->>Caller: list
```

| Term | Here |
|------|------|
| Aspect | `LoggingAspect` |
| Advice | `logBefore`, `logAfter` |
| Pointcut | `execution(* com.codingco.step02_aop.BookService.getAllBooks(..))` |
| Weaving | Spring building the proxy at startup |

## Run
**02 AOP**:
```
Before calling getAllBooks
Book: Modern Java
Book: Beginning Groovy
Book: Beginning Scala
After calling getAllBooks
```

Note: `getBean` asks for the **interface** `BookService`, because the proxy implements the interface
and is not a `BookServiceImpl`. `<aop:after>` runs even if the method throws.

## Exercise
1. Change `aop:after` to `aop:after-returning`. When would the difference show?
2. Ask for `BookServiceImpl.class` in `getBean`. Read the error.
