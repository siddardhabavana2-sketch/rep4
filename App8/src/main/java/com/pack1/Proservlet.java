package com.pack1;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ram")

public class Proservlet extends HttpServlet

{
	
	
	public void doPost(HttpServletRequest req,HttpServletResponse res ) throws ServletException,IOException
	{
		
		Productbean pbl=new Productbean();
		pbl.setPnum(req.getParameter("id1"));
		pbl.setPname(req.getParameter("id2"));
		pbl.setPcompany(req.getParameter("id3"));
		pbl.setPprice(req.getParameter("id4"));
		pbl.setPquty(req.getParameter("id5"));
		
		Productdb ss=new Productdb();
		int rowfirst=ss.data(pbl);
		
		
		
		

			if(rowfirst > 0)
			{
				req.setAttribute("msg","employe data inserted succesfully");
				req.getRequestDispatcher("empinsert.jsp").forward(req, res);
				//res.getWriter().println("Data inserted successfully");
				//req.getRequestDispatcher("Addproduct.jsp").forward(req, res);
//				res.setContentType("text/html");
//				PrintWriter pw = res.getWriter();
//
//				pw.println("<html>");
//		
//				pw.println("<body>");
//				pw.println("<center>");
//				pw.println("<h2 style='color:black;'>Data inserted successfully</h2>");
//				pw.println("<center>");
//				pw.println("</body>");
//				pw.println("</html>");
			}
		else
		{
			throw new RuntimeException("data not insert ");
		}
		
		
	}

}
