package com.exception.bootexceptionhandling.exceptionhandling;

public class UserNotFoundException extends RuntimeException{

	public UserNotFoundException(String message) {
		super(message);
	}

	
}
