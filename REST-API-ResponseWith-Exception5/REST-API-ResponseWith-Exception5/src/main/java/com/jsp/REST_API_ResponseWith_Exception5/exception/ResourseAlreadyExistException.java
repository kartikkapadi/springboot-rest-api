package com.jsp.REST_API_ResponseWith_Exception5.exception;

public class ResourseAlreadyExistException extends RuntimeException {

    public ResourseAlreadyExistException(String message) {
        super(message);
    }
}