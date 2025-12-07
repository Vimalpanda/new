<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Contact</title>
</head>
<body style="background:#ffe5d4; padding:30px;">

<h2>Edit Contact</h2>

<%
    com.contactmanager.Contact c =
        (com.contactmanager.Contact) request.getAttribute("contact");
    int index = (Integer) request.getAttribute("index");
%>

<form action="updateContact" method="post">

    <input type="hidden" name="index" value="<%= index %>">

    Name: <input type="text" name="name" value="<%= c.getName() %>"><br><br>
    Email: <input type="text" name="email" value="<%= c.getEmail() %>"><br><br>
    Phone: <input type="text" name="phone" value="<%= c.getPhone() %>"><br><br>

    <button type="submit"
        style="padding:10px 20px; background:#007bff; color:white;">
        Update
    </button>

</form>

</body>
</html>
