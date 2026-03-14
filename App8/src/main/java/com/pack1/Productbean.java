package com.pack1;

import java.io.Serializable;

public class Productbean implements Serializable
{
	private String pnum;
	private String pname;
	private String pcompany;
	private String pprice;
	private String pqty;
	
	public Productbean() {}
	
	public String getPnum() {
		return pnum;
	}
	public void setPnum(String pnum) {
		this.pnum = pnum;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPcompany() {
		return pcompany;
	}
	public void setPcompany(String pcompany) {
		this.pcompany = pcompany;
	}
	public String getPprice() {
		return pprice;
	}
	public void setPprice(String pprice) {
		this.pprice = pprice;
	}
	public String getPquty() {
		return pqty;
	}
	public void setPquty(String pquty) {
		this.pqty = pquty;
	}

}
