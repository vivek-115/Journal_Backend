package com.example.journal.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import lombok.extern.slf4j.Slf4j;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
	
	@ExceptionHandler(NotFoundException.class)
	public ResponseEntity<ApiError> notFoundException(NotFoundException ex){
		ApiError apiError=new ApiError(ex.getLocalizedMessage(),HttpStatus.NOT_FOUND);
		return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ApiError> badRequestException(BadRequestException ex){
		ApiError apiError=new ApiError(ex.getLocalizedMessage(),HttpStatus.BAD_REQUEST);
		return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
	}
	
	@ExceptionHandler(UsernameNotFoundException.class)
	public ResponseEntity<ApiError> userNotFoundException(UsernameNotFoundException ex){
		ApiError apiError=new ApiError(ex.getLocalizedMessage(),HttpStatus.NOT_FOUND);
		return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiError> getAllException(Exception ex){
		log.error(ex.getMessage());
		System.out.println(ex);
		ApiError apiError=new ApiError("Invalid Exception: "+ex.getLocalizedMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		return ResponseEntity.status(apiError.getStatusCode()).body(apiError);
	}

}
