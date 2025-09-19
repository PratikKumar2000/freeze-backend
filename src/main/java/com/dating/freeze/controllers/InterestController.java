package com.dating.freeze.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dating.freeze.models.Interest;
import com.dating.freeze.services.InterestService;

@Controller
@RequestMapping("/app/v1/interests")
public class InterestController {
	
	private final InterestService interestService;
	
	public InterestController(InterestService interestService) {
		this.interestService = interestService;
	}
	
	
	@GetMapping("/")
	public ResponseEntity<List<Interest>> getAllInterests() {
		return ResponseEntity.ok(interestService.getAllInterests());
	}
	
}
