package com.pack1;

import java.sql.Connection;
import java.sql.DriverManager;

public class Dbconnnect 


{
	
	static Connection con = null;
	static
		{
		try {
			Class.forName(Dbinfo.Driver);
			con=DriverManager.getConnection(Dbinfo.url,Dbinfo.dbuse,Dbinfo.dbpas);
		}
		catch(Exception e) {
			System.out.println("Exception Occured In DbConnect Class");
			e.printStackTrace();
		}
		}
		
		public static Connection connect() 
		{
		return con;
	      }

}
