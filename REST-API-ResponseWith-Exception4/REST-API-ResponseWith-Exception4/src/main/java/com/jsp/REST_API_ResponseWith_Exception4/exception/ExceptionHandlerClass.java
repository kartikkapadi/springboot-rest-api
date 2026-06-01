package com.jsp.REST_API_ResponseWith_Exception4.exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerClass {

	@ExceptionHandler(ResourseAlreadyExistException.class)
	public ResponseEntity<String> handleResourseAlreadyExistException(ResourseAlreadyExistException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(409));
	}

	@ExceptionHandler(ResourseNotFoundException.class)
	public ResponseEntity<String> handleResourseNotFoundException(ResourseNotFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(404));
	}

	@ExceptionHandler(NoModifactionException.class)
	public ResponseEntity<String> handleNoModifactionException(NoModifactionException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(304));
	}

	@ExceptionHandler(OnEntityFoundException.class)
	public ResponseEntity<String> handleOnEntityFoundException(OnEntityFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(404));
	}
}
