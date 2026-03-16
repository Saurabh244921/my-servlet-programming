<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<% 
String name = "saurabh kumar";
out.print(name);
%>
<%
    session.setAttribute("company_name" , "rajput farm");

%>
<form action="output.jsp" method="get">
<input type="text" name="name1" placeholder="Enter your Name"/>
<input type="submit" value="Click me"/>
</form>
</body>
</html>