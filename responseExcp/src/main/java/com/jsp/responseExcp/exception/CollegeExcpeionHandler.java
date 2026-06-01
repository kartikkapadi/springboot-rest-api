package com.jsp.responseExcp.exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class CollegeExcpeionHandler {

	@ExceptionHandler(exception=resourcealreadyexistexception.class)
	@ResponseBody
	public ResponseEntity<String> handlerresourcealreadyexistexception(resourcealreadyexistexception ex)
	{
		return new ResponseEntity<String>(ex.getMessage(),HttpStatusCode.valueOf(500));
	}
}
	