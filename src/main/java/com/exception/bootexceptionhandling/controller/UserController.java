package com.exception.bootexceptionhandling.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exception.bootexceptionhandling.exceptionhandling.InvalidIdException;
import com.exception.bootexceptionhandling.exceptionhandling.UserNotFoundException;

@RestController
@RequestMapping("api/users")
public class UserController {

//	This is default error handling
//	No proper message
//	500 is not a proper status code
//	No control over response
	
//	@GetMapping("/{id}")
//	public String getUser(@PathVariable int id) {
//		if(id<=0) {
//			throw new RuntimeException("Invalid Id");
//		}
//		else {
//			return "user found";
//		}
//	}
	
	@GetMapping("/{id}")
	public String getUser(@PathVariable int id) {
		if(id<0) {
			throw new InvalidIdException("Invalid user Id");
		}
		else if(id==0){
			throw new UserNotFoundException("No user found on this id");
		}
		else {
			return "user found";
		}
	}
	
	
//	Controller level Exception handling
	
//	@ExceptionHandler(UserNotFoundException.class)
//	public ResponseEntity<String> handleUserNotFoundException(UserNotFoundException userNotFoundException){
//		return new ResponseEntity<String>(userNotFoundException.getMessage(),HttpStatus.NOT_FOUND);
//	}
//	
//	@ExceptionHandler(InvalidIdException.class)
//	public ResponseEntity<String> handleInvalidIdException(InvalidIdException invalidIdException){
//		return new ResponseEntity<String>(invalidIdException.getMessage(),HttpStatus.BAD_REQUEST);
//	}
	
	
}
