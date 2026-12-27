# Spring Web MVC: Zero to Hero (VS Code)

A hands-on project based on Chapter 5, *Building Java Web Applications with Spring Web MVC*.
Eight small steps go from "what is dependency injection" to a validated bookstore app with a database.

## Learning path

| # | Guide | You learn | Run configuration |
|---|-------|-----------|-------------------|
| 0 | [Setup](docs/00-setup.md) | JDK, Maven, VS Code | - |
| 1 | [IoC and DI](docs/01-ioc-di.md) | tight vs loose coupling | 01 DI |
| 2 | [AOP](docs/02-aop.md) | cross-cutting concerns | 02 AOP |
| 3 | [JdbcTemplate](docs/03-jdbctemplate.md) | removing JDBC boilerplate | 03 JdbcTemplate |
| 4 | [Hello MVC](docs/04-hello-mvc.md) | DispatcherServlet request flow | 04 Hello MVC |
| 5 | [Interface controller](docs/05-interface-controller.md) | URL to bean mapping | 05 Interface controller |
| 6 | [Annotation controller](docs/06-annotation-controller.md) | `@Controller`, `@GetMapping` | 06 Annotation controller |
| 7 | [Forms](docs/07-forms.md) | data binding, redirect | 07 Forms |
| 8 | [Capstone](docs/08-capstone.md) | validation, database, two contexts | 08 Capstone |

Reference: [Book errata](docs/book-errata.md) · [Exercise answers](docs/exercise-answers.md) · [Troubleshooting](docs/troubleshooting.md) · [Moving to Spring 6](docs/spring6-migration.md)

## Folder map

```
src/main/java/com/codingco/stepNN_*   Java code, one package per step
src/main/resources/                   XML for steps 1-3, SQL scripts
webapps/stepNN/                       web.xml, servlet XML, JSP for steps 4-8
common/WebLauncher.java               embedded Tomcat (no server install)
.vscode/launch.json                   one Run entry per step
```

## Versions

Spring 4.3.30, Tomcat 9 (`javax.servlet`), H2, Java 11 bytecode (JDK 11 or newer).
This stays close to the book (Spring 3.2) so its XML and JSP still make sense.
**Spring 4.3 is end of life: use this to learn, not for new production apps.**

## How this was tested

All 8 steps were compiled with `javac` and run on JDK 21 with Ubuntu's Spring 4.3.30 and Tomcat 9 packages.
Maven Central was not reachable, so `pom.xml` and the Maven commands have **not** been run.
The library versions in `pom.xml` differ slightly from the Ubuntu ones for Tomcat, H2 and AspectJ.
