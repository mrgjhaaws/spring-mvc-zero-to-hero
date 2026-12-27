# Exercise answers (hints)

**Step 1:** (1) `ref="bike"`. (2) New class implementing `Vehicle`, new `<bean>`, change `ref`.
(3) Add a constructor, make the field `final`, use `<constructor-arg ref="car"/>`.

**Step 2:** (1) `after-returning` is skipped when the method throws. (2) `BeanNotOfRequiredTypeException`.

**Step 3:** (1) `WHERE LOWER(b.title) LIKE LOWER(?)` with `"%" + word + "%"`.
(2) `LEFT JOIN`, and skip adding a `null` author.

**Step 4:** (2)
```java
@GetMapping("/hello")
public String hello(@RequestParam(defaultValue = "friend") String name, Model model) {
    model.addAttribute("name", name);
    return "hello";
}
```
JSP: `<c:out value="${name}"/>`

**Step 5:** a second class plus a second named bean.

**Step 6:** `@RequestParam long id`, filter `getBookList()`, handle "not found".

**Step 8:** (1) `@PostMapping` + `DELETE FROM book WHERE id = ?`. (3) `root-context.xml`, because
the service bean lives there.
