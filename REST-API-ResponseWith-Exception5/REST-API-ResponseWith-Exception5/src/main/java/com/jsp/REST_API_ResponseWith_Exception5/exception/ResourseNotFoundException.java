package com.jsp.REST_API_ResponseWith_Exception5.exception;

public class ResourseNotFoundException extends RuntimeException {

    public ResourseNotFoundException(String message) {
        super(message);
    }
}