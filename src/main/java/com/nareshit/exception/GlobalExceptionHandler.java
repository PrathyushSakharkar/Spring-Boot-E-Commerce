package com.nareshit.exception;

import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.nareshit.model.ErrorMessage;
import com.nareshit.utility.Constants;

@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomerIdNotFoundException.class)
	public ResponseEntity<Object> exceptionHandler(CustomerIdNotFoundException ex){
		
		List<String> list = new ArrayList<>();
		
		list.add("Error details : Customer Id Not found");
		list.add("Error Message "+ ex.getLocalizedMessage());
		list.add("TimeStamp : "+System.currentTimeMillis());
		
		ErrorMessage err = new ErrorMessage( HttpURLConnection.HTTP_BAD_REQUEST , Constants.FAILED , "ID not found" , list );
		
		return ResponseEntity.ok(err);
		
	}
	
	@ExceptionHandler(InternalServerErrorException.class)
	public ResponseEntity<Object> internalErrorHandler(InternalServerErrorException ex){
		
		List<String> list = new ArrayList<>();
		list.add("Error details : Customer Id Not found");
		list.add("Error Message "+ ex.getLocalizedMessage());
		list.add("TimeStamp : "+System.currentTimeMillis());
		
		ErrorMessage err = new ErrorMessage(HttpURLConnection.HTTP_INTERNAL_ERROR, Constants.FAILURE, "Internal server error", list);
		
		return ResponseEntity.ok(err);
	}
	
}
