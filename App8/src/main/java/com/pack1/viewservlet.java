package com.pack1;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/view")
public class viewservlet extends HttpServlet
{

	protected void doGet(HttpServletRequest req,HttpServletResponse res)throws IOException
	{
		
		try {
			viewdao aobj=new viewdao();
			ArrayList<Productbean>   al= aobj.productdatavew();
			req.setAttribute("list",al);
			req.getRequestDispatcher("view.jsp").forward(req, res);
			
			
			
			
			
			
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		
	}
	
	
}
