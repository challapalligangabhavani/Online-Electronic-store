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
			
		String data=(String)request.getAttribute("msg");
		out.println(data+" <br>");
		      
			
		%>
		<jsp:include page="CustomerLogin.html"></jsp:include>
	
	</h2>

</body>
</html>