package com.jsp.REST_API_ResponseWith_Exception1.Excption;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.jsp.REST_API_ResponseWith_Exception1.Service.UniService;

@RestControllerAdvice
public class UniException {
	@ExceptionHandler(exception = ResourseAleadyExistException.class)
	public ResponseEntity<String> handleResourseAlreadyExistException(ResourseAlreadyExistException ex) {
		return new ResponseEntity<String>(ex.getMessage(), HttpStatusCode.valueOf(500));
	}

	@ExceptionHandler(exception = ResponseNotFoundException.class)
	public ResponseEntity<String> handleResponseNotFoundException(ResponseNotFoundException ex) {
		return new ResponseEntity<String>(ex.getMessage(), HttpStatusCode.valueOf(500));
	}
	
	@ExceptionHandler(exception = OnEntityFoundException.class)
	//@ResponseBody
	public ResponseEntity<String>handleOnEntityFoundException(OnEntityFoundException ef){
		return new ResponseEntity<String>(ef.getMessage(),HttpStatusCode.valueOf(500));
	}
	@ExceptionHandler(exception = NoModifactionException.class)
	//@ResponseBody
	public ResponseEntity<String>handleNoModifactionException(NoModifactionException ef){
		return new ResponseEntity<String>(ef.getMessage(),HttpStatusCode.valueOf(500));
	}
	@ExceptionHandler(exception = EntityNotUpdateException.class)
	public ResponseEntity<String> handleEntityNotUpdateException(EntityNotUpdateException ex) {
		return new ResponseEntity<String>(ex.getMessage(), HttpStatusCode.valueOf(500));
	}
}
