package com.GlobalExceptionHandler;

//import org.apache.catalina.loader.ResourceEntry;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

	@ExceptionHandler(NameNotFoundException.class)
	public ResponseEntity<Object> rest(NameNotFoundException e)
	{
		return new ResponseEntity<Object>(e.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ColourNotFoundException.class)
	public ResponseEntity<Object> rest(ColourNotFoundException e)
	{
		return new ResponseEntity<Object>(e.getMessage(),HttpStatus.NOT_FOUND);
	}

}
