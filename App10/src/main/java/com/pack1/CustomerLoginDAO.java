package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class CustomerLoginDAO {
	
	public CustomerBean checkCustomer(String cname,String cpwd)
	
	{
		CustomerBean cbean=null;
		int rowCount=0;
		try 
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("select * from customer where uname=? and pword=?");
			pstmt.setString(1,cname);
			pstmt.setString(2,cpwd);
			ResultSet rs=pstmt.executeQuery();
			while(rs.next())
			{
				cbean=new CustomerBean();
				cbean.setUname(rs.getString(1));
				cbean.setPword(rs.getString(2));
				cbean.setFname(rs.getString(3));
				cbean.setLname(rs.getString(4));
				cbean.setAddr(rs.getString(5));
				cbean.setMid(rs.getString(6));
				cbean.setPhno(rs.getString(7));
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return cbean;
	}

}
