<%@page import="java.util.Iterator"%>
<%@page import="com.pack1.ProductBean"%><%@page import="java.util.ArrayList"%>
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
		CustomerBean cbean=(CustomerBean)session.getAttribute("CustomerBean");
		ArrayList<ProductBean> a2=(ArrayList<ProductBean>)session.getAttribute("ProductList");
		out.println("Hello "+cbean.getFname() +" Products <br>");
		
		if(a2.size()==0)
		{
			out.println("Product data is Empty");
		}
		else
		{
			Iterator<ProductBean> i=a2.iterator();
			while(i.hasNext())
			{
				ProductBean pb=i.next();
				out.println(pb.getP_code()+" "+pb.getP_name()+" "+pb.getP_company()+" "+pb.getP_price()+" "+pb.getP_qty()
				+"<a href='buy?pcode="+pb.getP_code()+" '> buy</a><br>");
			}
		}
		%>
		<a href="logout">LogOUt</a><br>
	</h2>

</body>
</html>