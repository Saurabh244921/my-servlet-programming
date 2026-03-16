<%@ page import="model.Portfolio" %>
<%
    Portfolio p = (Portfolio) request.getAttribute("portfolioData");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>About Me</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <div class="container">
        <h1>About Me</h1>

        <h2><%= p.getName() %></h2>

        <p>
            <%= p.getAbout() %>
        </p>

        <h3>Skills</h3>
        <p>
            <%= p.getSkills() %>
        </p>

        <a href="portfolio">Back to Home</a>
    </div>

</body>
</html>
