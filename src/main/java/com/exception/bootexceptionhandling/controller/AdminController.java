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
@RequestMapping("/api/admins")
public class AdminController {
	
//			Controller level Exception handling

	@GetMapping("/{id}")
	public String getUser(@PathVariable int id) {
		if(id<0) {
			throw new InvalidIdException("Invalid admin Id");
		}
		else if(id==0){
			throw new UserNotFoundException("No admin found on this id");
		}
		else {
			return "Admin  found";
		}
	}
	
//	Controller level exception handling
	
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
