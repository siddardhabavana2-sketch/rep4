package com.pack1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class viewdao 
{
	ArrayList<Productbean>	al=new ArrayList<Productbean>();
	
       public ArrayList<Productbean> productdatavew() throws Exception
       {
    	 
    	   Connection con=Dbconnnect.connect();
    	      PreparedStatement pstmt=con.prepareStatement("select * from product");
    	      
    	      ResultSet ss=pstmt.executeQuery();
    	      
    	      while(ss.next())
    	      {
    	    	  Productbean si=new Productbean();
    	    	 si.setPnum(ss.getString(1));
    	    	 si.setPname(ss.getString(2));
    	    	 si.setPcompany(ss.getString(3));
    	    	 si.setPprice(ss.getString(4));
    	    	 si.setPquty(ss.getString(5));
    	    	 al.add(si);
    	    	 
    	      }
    	      return al;
    	     
       }

}
