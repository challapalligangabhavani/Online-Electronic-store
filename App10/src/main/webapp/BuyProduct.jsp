<%@page import="com.pack1.ProductBean"%>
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
			ProductBean pb=(ProductBean)request.getAttribute("ProductBean");
			if(pb==null){
		%>
		<p>Error: Product details not found.</p>
		<%} else { %>
			<form action="confirmbuy" method="post">
				 <input type="hidden" name="pcode" value="<%= pb.getP_code() %>"/>
				Product Name: <%= pb.getP_name() %><br/>
        		Company: <%= pb.getP_company() %><br/>
        		Price: <%= pb.getP_price() %><br/>
       			Quantity: <input type="number" name="qty"  required/><br/>
        		<input type="submit" value="Buy"/>
					
			</form>
		<% } %>
		</h2>

</body>
</html>