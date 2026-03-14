package com.pack1;

import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

public class Classa implements ServletContextAttributeListener,ServletContextListener
{
	
	
	public void contextInitilazied(ServletContextEvent sec)
	
{
	
System.out.println("ServletContxet object Initilized");

}
}