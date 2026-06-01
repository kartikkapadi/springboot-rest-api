package com.jsp.REST_API_ResponseWith_Exception.Exception;

public class ResourseAlreadyExistException  extends RuntimeException{

	public ResourseAlreadyExistException() {
	}
	public ResourseAlreadyExistException(String massage) {
	
	super(massage);
	}
}
