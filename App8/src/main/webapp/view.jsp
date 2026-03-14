<%@page import="com.pack1.Productbean"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Iterator"%>






<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<center>

<h1>

<%

ArrayList<Productbean> al=(ArrayList<Productbean>)request.getAttribute("list");
if(al.size()==0)
{
	out.println("data is not inserted");
}
else
{
	Iterator<Productbean> si=al.iterator();

	
	while(si.hasNext())
	{
		Productbean s=si.next();
		out.println(s.getPnum()+""+s.getPname()+""+s.getPcompany()+""+s.getPprice()+""+s.getPquty());
	}
}

%>


</h1>
</center>




</body>
</html>