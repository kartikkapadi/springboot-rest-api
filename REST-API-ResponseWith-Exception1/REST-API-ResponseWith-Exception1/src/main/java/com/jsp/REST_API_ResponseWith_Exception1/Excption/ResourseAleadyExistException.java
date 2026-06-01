package com.jsp.REST_API_ResponseWith_Exception1.Excption;

public class ResourseAleadyExistException extends RuntimeException {
public ResourseAleadyExistException() {
}
public ResourseAleadyExistException(String massage) {
super(massage);
}
}
