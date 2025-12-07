<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Add Contact</title>
</head>
<body style="background-color:#ffe5d4; padding:50px;">

<h2 style="font-size:28px;">Add Contact</h2>

<form action="addContact" method="post" style="font-size:18px;">
    Name: <input type="text" name="name" style="font-size:16px;"><br><br>
    Email: <input type="text" name="email" style="font-size:16px;"><br><br>
    Phone: <input type="text" name="phone" style="font-size:16px;"><br><br>

    <button type="submit"
            style="padding:12px 25px; font-size:18px; background:#007bff;
                   color:white; border:none; border-radius:6px; cursor:pointer;">
        Add
    </button>
</form>

</body>
</html>
