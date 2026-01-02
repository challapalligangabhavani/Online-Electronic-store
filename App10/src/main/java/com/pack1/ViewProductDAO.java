package com.pack1;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ViewProductDAO 
{
	ArrayList<ProductBean> a1=new ArrayList<ProductBean>();
	
	public ArrayList<ProductBean> ViewProduct()
	{
		
		
	try 
	{
		Connection con=DBConnect.connect();
		PreparedStatement pstmt=con.prepareStatement("select * from productt");
		ResultSet rs=pstmt.executeQuery();
		while(rs.next())
		{
			ProductBean pb= new ProductBean();
			pb.setP_code(rs.getString(1));
			pb.setP_name(rs.getString(2));
			pb.setP_company(rs.getString(3));
			pb.setP_price(rs.getString(4));
			pb.setP_qty(rs.getString(5));
			a1.add(pb);
		}
		
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	return a1;
	}
	

}
