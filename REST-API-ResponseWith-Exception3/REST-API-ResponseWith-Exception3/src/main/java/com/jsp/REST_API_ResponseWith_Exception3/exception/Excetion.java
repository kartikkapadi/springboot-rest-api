package com.jsp.REST_API_ResponseWith_Exception3.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class Excetion {

	@ExceptionHandler(ResourceAlreadyExistException.class)
	public ResponseEntity<String> handleResourceAlreadyExistException(ResourceAlreadyExistException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatus.CONFLICT);
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(NoModificationException.class)
	public ResponseEntity<String> handleNoModificationException(NoModificationException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_MODIFIED);
	}

	@ExceptionHandler(NoEntityFoundException.class)
	public ResponseEntity<String> handleNoEntityFoundException(NoEntityFoundException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(EntityNotUpdateException.class)
	public ResponseEntity<String> handleEntityNotUpdateException(EntityNotUpdateException ex) {

		return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
	}
}