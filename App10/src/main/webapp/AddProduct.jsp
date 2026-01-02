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
		<h2>
			<%
			AdminBean ab=(AdminBean)session.getAttribute("AdminBean");
				String data=(String)request.getAttribute("msg");
				out.println(data+" Mr. "+ab.getA_fname()+ab.getA_lname()+"<br>");
			
			%>
			<a href="AddProduct.html">Add Product</a><br>
			<a href="view1">View Product</a><br>
			<a href="logout">LogOUt</a><br>
		
		</h2>

</body>
</html>