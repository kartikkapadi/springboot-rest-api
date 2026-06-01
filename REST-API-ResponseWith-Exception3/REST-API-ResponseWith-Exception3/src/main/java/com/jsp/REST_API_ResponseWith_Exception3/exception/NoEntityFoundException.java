package com.jsp.REST_API_ResponseWith_Exception3.exception;

public class NoEntityFoundException extends RuntimeException {

    public NoEntityFoundException(String message) {
        super(message);
    }
}