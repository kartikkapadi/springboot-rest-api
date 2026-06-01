package com.jsp.ModelAttribute.config;

public class Register {
	
	private String  username;
	private String password ;
	public Register() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Register(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "Register [username=" + username + ", password=" + password + "]";
	}
	

}
