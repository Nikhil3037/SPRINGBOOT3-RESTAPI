package com.aadiandjava;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  //to handle the exception came in your  whole application
public class AppExceptionHandler {

//	@ExceptionHandler   //to handle the Exception
//	public ErrorResponse handleException(Exception e)
//	{
//		ErrorResponse response=new ErrorResponse();
//		
//		response.setMsg(e.getMessage());
//		
//		response.setDateTime(LocalDateTime.now());
//		
//		return response;
//	}
	
	
	@ExceptionHandler   //to handle the Exception
	public ResponseEntity<ErrorResponse>handleException(Exception e)
	{
		ErrorResponse response=new ErrorResponse();
		
		response.setMsg(e.getMessage());
		
		response.setDateTime(LocalDateTime.now());
		
		return new ResponseEntity<ErrorResponse>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
