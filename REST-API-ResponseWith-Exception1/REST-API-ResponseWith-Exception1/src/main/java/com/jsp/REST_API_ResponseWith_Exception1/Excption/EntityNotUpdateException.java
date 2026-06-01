package com.jsp.REST_API_ResponseWith_Exception1.Excption;

public class EntityNotUpdateException extends RuntimeException {
	public EntityNotUpdateException() {
	}

	public EntityNotUpdateException(String massage) {
		super(massage);
	}
}
