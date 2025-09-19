package com.dating.freeze.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dating.freeze.models.LikeRelationship;
import com.dating.freeze.models.MatchRelationship;
import com.dating.freeze.models.Person;
import com.dating.freeze.models.User;
import com.dating.freeze.repositories.PersonRepository;
import com.dating.freeze.repositories.UserRepository;

import java.util.Objects;

@Service
public class PersonService {
	
	private final PersonRepository personRepository;
	private final UserRepository userRepository;
	
	public PersonService(PersonRepository personRepository, UserRepository userRepository) {
		this.personRepository = personRepository;
		this.userRepository = userRepository;
	}
	
	public List<User> findLikedUsers(Long userId) {
		return personRepository.findLikedUsers(userId).stream()
				.map(LikeRelationship::getTargetUser)
				.map(Person::getId)
				.map(id -> userRepository.findById(id).orElse(null)).filter(Objects::nonNull).toList();
	}
	
	public List<User> recommendedLikedPersons(Long userId) {
		return personRepository.recommendedLikedPersons(userId).stream()
				.map(Person::getId)
				.map(id -> userRepository.findById(id).orElse(null)).filter(Objects::nonNull).toList();
			
	}
	
	public List<User> recommendedLikedAndMatchedPersons(Long userId) {
		return personRepository.recommendedLikedAndMatchedPersons(userId).stream()
				.map(Person::getId)
				.map(id -> userRepository.findById(id).orElse(null)).filter(Objects::nonNull).toList();
	}
	
	public List<User> recommendedMatchedPersons(Long userId) {
		return personRepository.recommendedMatchedPersons(userId).stream()
				.map(Person::getId)
				.map(id -> userRepository.findById(id).orElse(null)).filter(Objects::nonNull).toList();
	}
	
	public List<User> findMatchedUsers(Long userId) {
		return personRepository.findMatchedUsers(userId).stream()
				.map(MatchRelationship::getTargetUser)
				.map(Person::getId)
				.map(id -> userRepository.findById(id).orElse(null)).filter(Objects::nonNull).toList();
	}
	
}
