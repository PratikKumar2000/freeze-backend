package com.dating.freeze.services;

import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.dating.freeze.dto.LoginRequest;
import com.dating.freeze.models.User;
import com.dating.freeze.repositories.UserRepository;


@Service
public class AuthenticationService {
	
	private final AuthenticationProvider authenticationProvider;
	private final UserRepository userRepository;
	
	public AuthenticationService(AuthenticationProvider authenticationProvider, UserRepository userRepository) {
		this.authenticationProvider = authenticationProvider;
		this.userRepository = userRepository;
	}
	
	public User authenticate(LoginRequest input) {
        authenticationProvider.authenticate(
                new UsernamePasswordAuthenticationToken(
                        input.getEmail(),
                        input.getPassword()
                )
        );

        return userRepository.findByEmail(input.getEmail())
                .orElseThrow();
    }
	
}
