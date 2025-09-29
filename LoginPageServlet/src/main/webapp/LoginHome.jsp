<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registration Form</title>
</head>
<body>

<h1>Registration Form</h1>
<form action="goServ" method="post">
    Enter your name: <input type="text" name="name" /><br>
    Enter your age: <input type="text" name="age" /><br>
    Set your password: <input type="password" name="pswd" /><br>
    <input type="submit" value="Submit" />
</form>

<%
   
    Boolean b = (Boolean) request.getAttribute("Truevalue");
    if (b != null && b) {
%>
    <p style="color:red;">Please fill your credentilas</p>
<%
    }
%>

</body>
</html>
