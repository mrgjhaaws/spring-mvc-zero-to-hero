# Moving to Spring 6 (not tested here)

Do this as an advanced exercise on a copy.

1. JDK 17+, set `maven.compiler.release` to 17, Spring 6.x, Tomcat 10.1.x.
2. Add the `-parameters` compiler flag (needed for `@RequestParam` without an explicit name).
3. Replace `javax.servlet` with `jakarta.servlet` in Java.
4. Update the `web.xml` namespace to Jakarta EE (version 6.0).
5. Replace the JSTL jars with the Jakarta JSTL API and implementation, and the taglib URI with `jakarta.tags.core`.
6. Step 5's `Controller` interface still exists; prefer annotations.

For a new project, start with Spring Boot, which replaces most of this XML.
