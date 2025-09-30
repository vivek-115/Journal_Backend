package com.example.journal.exceptions;

public class BadRequestException extends RuntimeException{
	
	public BadRequestException(String ex) {
		super(ex);
	}

}
