package com.jsp.REST_API_ResponseWith_Exception5.exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(ResourseAlreadyExistException.class)
	public ResponseEntity<String> handleAlreadyExist(ResourseAlreadyExistException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(409));
	}

	@ExceptionHandler(ResourseNotFoundException.class)
	public ResponseEntity<String> handleNotFound(ResourseNotFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(404));
	}

	@ExceptionHandler(NoModifactionException.class)
	public ResponseEntity<String> handleNoModification(NoModifactionException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(304));
	}

	@ExceptionHandler(OnEntityFoundException.class)
	public ResponseEntity<String> handleNoEntity(OnEntityFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(404));
	}
}