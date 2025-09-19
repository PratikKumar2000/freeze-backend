package com.dating.freeze.controllers;

import java.io.UnsupportedEncodingException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.dating.freeze.exceptions.UserNotFoundException;

import jakarta.mail.MessagingException;

@ControllerAdvice
public class ExceptionController {

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> catchUserNotFoundException(UserNotFoundException e) {
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User not found");
	}
	
	@ExceptionHandler({MessagingException.class, UnsupportedEncodingException.class})
	public ResponseEntity<String> catchEmailException(Exception e) {
		return ResponseEntity.status(500).body(e.getMessage());
	}
}
