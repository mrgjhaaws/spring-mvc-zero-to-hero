<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head><title>Add Book</title></head>
<body>
    <h1>Add Book</h1>
    <form:form method="post" modelAttribute="book">
        <p>Author<br/>
            <form:select path="author">
                <form:options items="${authorList}" itemValue="authorId" itemLabel="authorName"/>
            </form:select>
        </p>
        <p>Book Name<br/>
            <form:input path="bookTitle"/>
            <form:errors path="bookTitle" cssStyle="color:red"/>
            <form:errors path="author" cssStyle="color:red"/>
        </p>
        <input type="submit" value="Submit"/>
    </form:form>
</body>
</html>
