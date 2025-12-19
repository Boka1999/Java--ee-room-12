<%--
  Created by IntelliJ IDEA.
  User: gukas
  Date: 14.12.2025
  Time: 15:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Registration</title>
</head>
<body>
<%
String errorMessage = (String) request.getAttribute("errorMessage" );
if (errorMessage!= null){
    response.getWriter().println(errorMessage);
}

%>
<form method="post" action="/registration">
    <h1>Registration Page</h1> <br><br>
    <input name="name" type="text" placeholder="name"/><br><br>
    <input name="surname" type="text" placeholder="surname"/><br><br>
    <input name="year" type="number" placeholder="year"/><br><br>
    <input name="email" type="text" placeholder="email"/><br><br>
    <input name="password" type="text" placeholder="password"/><br><br>
    <input  type="submit" />
</form>

</body>
</html>
