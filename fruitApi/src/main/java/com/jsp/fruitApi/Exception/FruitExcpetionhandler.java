package com.jsp.fruitApi.Exception;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class FruitExcpetionhandler {
	
	@ExceptionHandler(exception=resourcealreadyexistexception.class)
	@ResponseBody
	public ResponseEntity<String> handleexp1(resourcealreadyexistexception ex)
	{
		return new  ResponseEntity<>(ex.getMessage(),HttpStatusCode.valueOf(500));
	}
}
