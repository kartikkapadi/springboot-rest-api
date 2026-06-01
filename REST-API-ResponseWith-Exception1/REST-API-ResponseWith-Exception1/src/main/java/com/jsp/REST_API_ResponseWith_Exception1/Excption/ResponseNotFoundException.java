package com.jsp.REST_API_ResponseWith_Exception1.Excption;

public class ResponseNotFoundException extends RuntimeException {
	public ResponseNotFoundException() {
	}

	public ResponseNotFoundException(String massage) {
		super(massage);
	}
}
