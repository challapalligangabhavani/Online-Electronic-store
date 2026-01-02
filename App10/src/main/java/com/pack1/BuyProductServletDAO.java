package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BuyProductServletDAO {
	public static ProductBean getProduct(String pcode)
	{
		ProductBean pb = null;
		try 
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("select * from productt where pcode=?");
			pstmt.setString(1, pcode);
			ResultSet rs=pstmt.executeQuery();
			if(rs.next())
			{
				
					pb =new ProductBean();
				 	pb.setP_code(rs.getString("pcode"));
					pb.setP_name(rs.getString("pname"));
					pb.setP_company(rs.getString("pcompany"));
					pb.setP_price(rs.getString("pprice"));
					pb.setP_qty(rs.getString("pqty"));
					//System.out.println("ProductBean from DAO: " + pb);

			}
		} 
		catch (Exception e) 
		{
			e.printStackTrace();
		}
		
		return pb;
	}

}
