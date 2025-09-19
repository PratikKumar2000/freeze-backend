package com.dating.freeze.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dating.freeze.dto.LoginRequest;
import com.dating.freeze.dto.UserDto;
import com.dating.freeze.exceptions.UserNotFoundException;
import com.dating.freeze.models.User;
import com.dating.freeze.services.AuthenticationService;
import com.dating.freeze.services.UserService;
import com.dating.freeze.utilities.JwtUtil;

@RestController
@RequestMapping("/app/v1/users")
public class UserController {
	
	private final UserService userService;
	private final AuthenticationService authenticationService;
	private final JwtUtil jwtUtil;
	
	public UserController(UserService userService, AuthenticationService authenticationService, JwtUtil jwtUtil) {
		this.userService = userService;
		this.authenticationService = authenticationService;
		this.jwtUtil = jwtUtil;
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> getToken(@RequestBody LoginRequest loginRequest) throws UserNotFoundException {
		try {
			User user = authenticationService.authenticate(loginRequest);
			return ResponseEntity.status(200).body(jwtUtil.generateToken(user));
		} catch (AuthenticationException e) {
			return ResponseEntity.status(401).body("Authentication failed: " + e.getMessage());
		}
	}
	
	@PostMapping("/signup")
	public ResponseEntity<String> signUp(@RequestBody UserDto user) {
		userService.createUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body("Successfully signed up");
	}
	
	@GetMapping("/") 
	public ResponseEntity<List<User>> getAllUsers() {
		return ResponseEntity.ok(userService.findAllUsers());
	}
	
	
}
