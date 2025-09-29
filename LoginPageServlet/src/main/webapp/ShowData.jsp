<%@ page import="java.util.ArrayList" %>
<%@ page import="model.Person" %>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h1>Please find logged in users here:</h1>
<%
ArrayList<Person> list = (ArrayList<Person>) request.getAttribute("List");
if (list != null) {
	int count=1;
    for (Person p : list) {
%>
        <p><%= count %> ) <%= p.getName() %></p>
        
       
<%
count+=1;
    }
}
%>
</body>
</html>