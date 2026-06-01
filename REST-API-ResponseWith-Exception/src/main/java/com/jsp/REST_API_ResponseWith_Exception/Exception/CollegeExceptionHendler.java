package com.jsp.REST_API_ResponseWith_Exception.Exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice

public class CollegeExceptionHendler {
@ExceptionHandler(exception = ResourseAlreadyExistException.class)
@ResponseBody
	public ResponseEntity<String> handleResourseAlreadyExistException(ResourseAlreadyExistException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(500));
		
	}
@ExceptionHandler(exception = ResourseNotFoundException.class)
@ResponseBody
	public ResponseEntity<String> handleResourseAlreadyExistException(ResourseNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(500));
		
	}

@ExceptionHandler(exception = NoEntitiesFoundException.class)
@ResponseBody
	public ResponseEntity<String> handelNoEntitiesFoundException(NoEntitiesFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(500));
		
	}

@ExceptionHandler(exception = NoModificationException.class)
@ResponseBody
	public ResponseEntity<String> handelNoModificationException(NoModificationException ex) {
		return new ResponseEntity<>(ex.getMessage(), HttpStatusCode.valueOf(500));
		
	}

}
