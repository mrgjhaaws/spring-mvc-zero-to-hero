# Step 6: Annotation-based controller

| Annotation / XML | Job |
|---|---|
| `<context:component-scan>` | find `@Controller` classes and register them |
| `<mvc:annotation-driven/>` | enable request mapping, binding, validation support |
| `@Controller` | this class handles web requests |
| `@GetMapping("/list_book.html")` | GET for this URL calls this method |
| `@Autowired` | inject the `BookService` bean |

Declare a controller **once**: either by scanning or as an XML bean, not both.
`@GetMapping` (Spring 4.3+) is short for `@RequestMapping(method = RequestMethod.GET)`.

## Run
**06 Annotation controller**: same page as step 5, with less code.

## Exercise
Add `@GetMapping("/book.html")` that takes `?id=1` and shows one book.
