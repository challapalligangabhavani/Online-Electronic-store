package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class CustomerRegisterDAO {
	
	public int register(CustomerBean cb) {
		int rowCount=0;
		try 
		{
			Connection con=DBConnect.connect();
			PreparedStatement pstmt=con.prepareStatement("insert into customer Values(?,?,?,?,?,?,?)");
			pstmt.setString(1,cb.getUname());
			pstmt.setString(2,cb.getPword());
			pstmt.setString(3,cb.getFname());
			pstmt.setString(4,cb.getLname());
			pstmt.setString(5,cb.getAddr());
			pstmt.setString(6,cb.getMid());
			pstmt.setString(7,cb.getPhno());
			rowCount=pstmt.executeUpdate();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return rowCount;
		
	}

}
