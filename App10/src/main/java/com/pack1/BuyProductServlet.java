package com.pack1;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/buy")
public class BuyProductServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pcode = request.getParameter("pcode");

        ProductBean pb = null;
		try {
			 pb = BuyProductServletDAO.getProduct(pcode);
			request.setAttribute("ProductBean", pb); // This name must match JSP
			RequestDispatcher rd = request.getRequestDispatcher("BuyProduct.jsp");
			rd.forward(request, response);
			//System.out.println("ProductBean in Servlet: " + pb);


		} catch (Exception e) {
			
			e.printStackTrace();
		}
        
    }
}
