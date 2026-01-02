package com.pack1;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/confirmbuy")
public class UpdatePurchaseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String pcode = request.getParameter("pcode");
        int pqty = Integer.parseInt(request.getParameter("qty"));

        double charge = UpdatePurchaseServletDAO.updateProductQty( pcode, pqty);

        if (charge>=0) {
        	request.setAttribute("charge", String.valueOf(charge));
            RequestDispatcher rd = request.getRequestDispatcher("OrderConfirmed.jsp");
            rd.forward(request, response);
        } else {
            response.getWriter().println("Error: Unable to update product or insufficient stock.");
        }

    }
}
