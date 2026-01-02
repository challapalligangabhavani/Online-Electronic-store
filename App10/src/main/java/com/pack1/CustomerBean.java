package com.pack1;

import java.io.Serializable;

public class CustomerBean implements Serializable{
	private String uname,pword,fname,lname,addr,mid,phno;
	
	

	public CustomerBean() {
		super();
	}

	public String getUname() {
		return uname;
	}

	public String getPword() {
		return pword;
	}

	public String getFname() {
		return fname;
	}

	public String getLname() {
		return lname;
	}

	public String getAddr() {
		return addr;
	}

	public String getMid() {
		return mid;
	}

	public String getPhno() {
		return phno;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public void setPword(String pword) {
		this.pword = pword;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public void setLname(String lname) {
		this.lname = lname;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}

	public void setPhno(String phno) {
		this.phno = phno;
	}
	
	
	

}/*
----------------------------------------- -------- ----------------------------
UNAME                                     NOT NULL VARCHAR2(25)
PWORD                                              VARCHAR2(25)
FNAME                                              VARCHAR2(25)
LNAME                                              VARCHAR2(25)
ADDR                                               VARCHAR2(25)
MID                                                VARCHAR2(25)
PHNO   */