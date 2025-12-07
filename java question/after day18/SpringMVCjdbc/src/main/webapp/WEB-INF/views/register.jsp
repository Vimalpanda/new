<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Register User</h2>
<form:form action="register" method="post" modelAttribute="user">
    Name: <form:input path="name"/><br/>
    Email: <form:input path="email"/><br/>
    <input type="submit" value="Register"/>
</form:form>

<c:if test="${not empty message}">
    <p style="color:green;">${message}</p>
</c:if>

</body>
</html>