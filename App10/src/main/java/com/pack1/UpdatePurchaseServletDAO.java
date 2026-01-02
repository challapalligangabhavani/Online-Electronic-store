package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.RequestDispatcher;

public class UpdatePurchaseServletDAO {
	public static double updateProductQty(String pcode,int pqty)
	{   
		double charge=0;
		double price=0;
		boolean status=false;
		try 
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("select pqty,pprice from productt where pcode=?");
			pstmt.setString(1, pcode);
			ResultSet rs=pstmt.executeQuery();
			
			if(rs.next())
			{
				int cQty = Integer.parseInt(rs.getString("pqty"));
				price=Double.parseDouble(rs.getString("pprice"));
				int newQty=cQty-pqty;
			
			if(newQty>=0)
			{
				PreparedStatement pstmt1=con.prepareStatement("update productt set pqty=? where pcode=?");
				pstmt1.setString(1, String.valueOf(newQty));
				pstmt1.setString(2, pcode);
				int row=pstmt1.executeUpdate();
				status=(row>0);
			}
			
			}
			if(status)
			{
				charge=price*pqty;
			}

			
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		return charge;
	}

}
