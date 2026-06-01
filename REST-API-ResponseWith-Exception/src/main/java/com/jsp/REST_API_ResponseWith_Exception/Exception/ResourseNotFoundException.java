package com.jsp.REST_API_ResponseWith_Exception.Exception;

public class ResourseNotFoundException extends RuntimeException {

	public ResourseNotFoundException()
	{
		
	}
	public ResourseNotFoundException (String message)
	{
		super(message);
	}
}
