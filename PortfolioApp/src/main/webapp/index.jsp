<%@ page import="model.Portfolio" %>
<%
    Portfolio p = (Portfolio) request.getAttribute("portfolioData");
%>

<!DOCTYPE html>
<html>
<head>
    <title>My Portfolio</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <h1>Welcome to My Portfolio</h1>

    <h2>Name: <%= p.getName() %></h2>

    <h3>About Me:</h3>
    <p><%= p.getAbout() %></p>

    <h3>Skills:</h3>
    <p><%= p.getSkills() %></p>

    <a href="contact.jsp">Contact Me</a>

</body>
</html>
