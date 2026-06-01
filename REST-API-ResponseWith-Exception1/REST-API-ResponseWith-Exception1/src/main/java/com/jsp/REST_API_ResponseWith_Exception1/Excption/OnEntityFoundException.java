package com.jsp.REST_API_ResponseWith_Exception1.Excption;

public class OnEntityFoundException extends RuntimeException {
	public OnEntityFoundException() {
	}

	public OnEntityFoundException(String massage) {
		super(massage);
	}
}
