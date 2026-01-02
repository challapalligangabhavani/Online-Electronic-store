package com.pack1;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/login")
public class AdminLoginServlet  extends HttpServlet
{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		System.out.println("inside");
		AdminBean abean=new AdminLoginDAO().CheckAdmin(req.getParameter("aname"), req.getParameter("apwd"));
		if(abean==null)
		{
			req.getRequestDispatcher("AdminLogin.html").forward(req, resp);
			
		}
		else
		{
			HttpSession session=req.getSession();
			session.setAttribute("AdminBean", abean);
			req.getRequestDispatcher("home.jsp").forward(req, resp);
			
		}
	}

}
