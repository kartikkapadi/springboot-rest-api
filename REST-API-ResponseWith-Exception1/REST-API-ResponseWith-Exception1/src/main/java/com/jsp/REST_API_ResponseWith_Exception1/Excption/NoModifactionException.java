package com.jsp.REST_API_ResponseWith_Exception1.Excption;

public class NoModifactionException extends RuntimeException {
public NoModifactionException() {
}

public NoModifactionException(String massage) {
super(massage);
}
}
