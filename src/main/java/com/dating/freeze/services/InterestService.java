package com.dating.freeze.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dating.freeze.models.Interest;
import com.dating.freeze.repositories.InterestRepository;

@Service
public class InterestService {

	private final InterestRepository interestRepository;
	
	public InterestService(InterestRepository interestRepository) {
		this.interestRepository = interestRepository;
	}
	
	public List<Interest> getAllInterests() {
		return interestRepository.findAll();
	}
}
