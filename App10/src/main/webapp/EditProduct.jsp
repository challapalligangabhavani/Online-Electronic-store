<%@page import="com.pack1.ProductBean"%>
<%@page import="java.util.ArrayList"%>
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
				AdminBean abean=(AdminBean)session.getAttribute("AdminBean");
				ProductBean pb=(ProductBean)request.getAttribute("pbiteam");
				out.println("Hello "+abean.getA_fname()+" please Edit<br>");
			
			%>
			<form action="update" method="post">
			Product  Price :<input type="text" name="pprice" value="<%=pb.getP_price()%>"><br>
			Product  Quantity :<input type="text" name="pqty" value="<%=pb.getP_qty() %>"><br>
			<input type="hidden" name="pcode" value=<%=pb.getP_code() %>>
			<input type="submit" value="update">
			
			</form>
		
		</h2>

</body>
</html>