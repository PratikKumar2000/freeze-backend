package com.dating.freeze.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dating.freeze.models.Prompt;
import com.dating.freeze.repositories.PromptRepository;

@Service
public class PromptService {
	
	private final PromptRepository promptRepository;
	
	public PromptService(PromptRepository promptRepository) {
		this.promptRepository = promptRepository;
	}
	
	
	public List<Prompt> getAllPrompts() {
		return promptRepository.findAll();
	}
	
}
