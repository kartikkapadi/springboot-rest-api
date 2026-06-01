package com.jsp.responseExcp.exception;

import org.springframework.beans.factory.annotation.Autowired;

import com.jsp.responseExcp.controller.Collegerepo;
import com.jsp.responseExcp.entity.College;

public class resourcealreadyexistexception  extends RuntimeException{
	
	
	
	public resourcealreadyexistexception ()
	{
		
	}
	public resourcealreadyexistexception(String message)
	{
		super(message);
	}

}
