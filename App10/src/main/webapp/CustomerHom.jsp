<%@page import="com.pack1.CustomerBean"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<center>
		<h2>
			<%
				CustomerBean cb=(CustomerBean)session.getAttribute("CustomerBean");
				out.println("welcome : Mr. "+cb.getFname()+"<br>");
			%>
			<a href="view2">View Product</a><br>
			<a href="logout">LogOUt</a><br>
		
		</h2>

</body>
</html>