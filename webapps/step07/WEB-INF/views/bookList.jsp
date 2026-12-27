<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head><title>Your Book Store</title></head>
<body>
    <h1>Books List</h1>
    <table border="1">
        <tr><th>Author</th><th>Book Title</th></tr>
        <c:forEach items="${bookList}" var="book">
            <tr>
                <td><c:out value="${book.author.authorName}"/></td>
                <td><c:out value="${book.bookTitle}"/></td>
            </tr>
        </c:forEach>
    </table>
    <p><a href="addBook.html">Add books</a></p>
</body>
</html>
