package com.dating.freeze.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dating.freeze.models.Prompt;
import com.dating.freeze.services.PromptService;

@Controller
@RequestMapping("/app/v1/prompts")
public class PromptController {

	private final PromptService promptService;
	
	public PromptController(PromptService promptService) {
		this.promptService = promptService;
	}
	
	
	@GetMapping("/")
	public ResponseEntity<List<Prompt>> getAllInterests() {
		return ResponseEntity.ok(promptService.getAllPrompts());
	}
	
}
