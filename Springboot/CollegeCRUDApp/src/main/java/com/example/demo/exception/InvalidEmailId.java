package com.example.demo.exception;

public class InvalidEmailId extends RuntimeException {
	
	public InvalidEmailId (String message) {
		super(message);
	}

}
