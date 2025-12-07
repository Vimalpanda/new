<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<h3> Scriptlet tag</h3>

<% int a = 10;
int b =30;
out.print("the value of a +b is " + (a+b) + "<br>");
out.print("the value of a * b is " + (a*b) + "<br>");
%>
<br>

<h3> Expression tag</h3>

<%
String s = " the value of s as jsp" ;
%>
<% out.print(s);%>
<br>
<%= s.toUpperCase() %>

<br>

<h3> Declaration tag</h3>

<%!
int val1 = 50;
int val2 =80;
int result = 0;
%>

<% result = val1 + val2 ; 
out.println("the result is" + result );
%>

</body>
</html>