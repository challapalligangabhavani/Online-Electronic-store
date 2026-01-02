<%@page import="java.util.Iterator"%>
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
				ArrayList<ProductBean> a1=(ArrayList<ProductBean>)session.getAttribute("ProductList");
				out.println("<u> Hello "+abean.getA_fname()+" These are your Data </u><br><br>");
				if(a1.size()==0)
				{
					out.println("Product data is Empty");
				}
				else
				{
					Iterator<ProductBean> i=a1.iterator();
					while(i.hasNext())
					{
						ProductBean pb=i.next();
						out.println(pb.getP_code()+" "+pb.getP_name()+" "+pb.getP_company()+" "+pb.getP_price()+" "+pb.getP_qty()
						+"<a href='edit?pcode="+pb.getP_code()+" '>Edit</a>"+" "
						+"<a href='delete?pcode="+pb.getP_code()+" '>Delete</a>"+"<br><br>");
					}
				}
			%>
		</h2>

</body>
</html>