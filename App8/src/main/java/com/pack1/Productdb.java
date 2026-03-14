package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class Productdb
{
	
	public int data(Productbean  pb)
	{
		int rowcount=0;
		
		try
		{
			Connection ss=Dbconnnect.connect();
			   PreparedStatement si=ss.prepareStatement("insert into product values(?,?,?,?,?)");
			    si.setString(1,pb.getPnum());
			    si.setString(2,pb.getPname());
			    si.setString(3,pb.getPcompany());
			    si.setString(4,pb.getPprice());
			    si.setString(5,pb.getPquty());
			    rowcount=si.executeUpdate();
			    
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return rowcount;
	}

}
