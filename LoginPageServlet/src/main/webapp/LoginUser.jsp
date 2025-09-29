<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Login here using your credentials</h1>
<form action="LoginServlet" method="post">
Enter your name: <input type="text" name="name"/><br>
Enter your password: <input type="password" name="password"/><br>
<input type="submit" value="Login"/>
</form>
</body>
</html>