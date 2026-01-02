package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/reg")
public class CustomerRegistrationServlet extends HttpServlet 
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
			
		CustomerBean cb=new CustomerBean();
		cb.setUname(req.getParameter("cname"));
		cb.setPword(req.getParameter("cpwd"));
		cb.setFname(req.getParameter("cfname"));
		cb.setLname(req.getParameter("clname"));
		cb.setAddr(req.getParameter("cadd"));
		cb.setMid(req.getParameter("cmail"));
		cb.setPhno(req.getParameter("cmobile"));
		
		CustomerRegisterDAO DAO_obj=new CustomerRegisterDAO();
		int rowCount=DAO_obj.register(cb);
		if(rowCount>0)
		{
			req.setAttribute("msg","Customer data Inserted Into DataBase");
			req.getRequestDispatcher("CustomerHome.jsp").forward(req, resp);
		}
		else
		{
			throw new RuntimeException("Customer Not Inserted");
		}
	}
	}	



