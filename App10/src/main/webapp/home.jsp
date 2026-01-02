<%@page import="com.pack1.AdminBean"%>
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
	<h1>
	<%
		AdminBean ab=(AdminBean)session.getAttribute("AdminBean");
		out.println("welcome : Mr. "+ab.getA_fname()+"<br>");
	
	%>
	<a href="AddProduct.html">Add Product</a><br>
			<a href="view1">View Product</a><br>
			<a href="logout">LogOUt</a><br>
		
	
	</h1>

</body>
</html>