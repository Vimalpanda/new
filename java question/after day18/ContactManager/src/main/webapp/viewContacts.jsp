<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>View Contacts</title>
</head>
<body style="background-color:#ffe5d4; padding:50px;">

<h2 style="font-size:28px;">Your Saved Contacts</h2>

<table border="1" cellpadding="10" 
       style="background:white; border-collapse: collapse;">
    <tr>
        <th>Name</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Actions</th>
    </tr>

    <%
        java.util.List<com.contactmanager.Contact> list =
            (java.util.List<com.contactmanager.Contact>) request.getAttribute("contacts");

        for (int i = 0; i < list.size(); i++) {
            com.contactmanager.Contact c = list.get(i);
    %>

    <tr>
        <td><%= c.getName() %></td>
        <td><%= c.getEmail() %></td>
        <td><%= c.getPhone() %></td>
        <td>
            <a href="editContact?index=<%= i %>">Edit</a> |
            <a href="deleteContact?index=<%= i %>" 
               onclick="return confirm('Delete this contact?');">
               Delete
            </a>
        </td>
    </tr>

    <% } %>
</table>

</body>
</html>
