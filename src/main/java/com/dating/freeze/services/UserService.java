package com.dating.freeze.services;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.dating.freeze.dto.LoginRequest;
import com.dating.freeze.dto.UserDto;
import com.dating.freeze.exceptions.UserNotFoundException;
import com.dating.freeze.models.Person;
import com.dating.freeze.models.User;
import com.dating.freeze.repositories.InterestRepository;
import com.dating.freeze.repositories.PersonRepository;
import com.dating.freeze.repositories.PromptRepository;
import com.dating.freeze.repositories.UserRepository;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import java.util.List;

@Service
public class UserService {
	
	private static final long TOKEN_EXPIRATION = 300_000L;
	
	private final UserRepository userRepository;
	private final InterestRepository interestRepository;
	private final PromptRepository promptRepository;
	private final PersonRepository personRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserService(UserRepository userRepository, InterestRepository interestRepository, 
			PromptRepository promptRepository, PersonRepository personRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.interestRepository = interestRepository;
		this.promptRepository = promptRepository;
		this.personRepository = personRepository;
		this.passwordEncoder = passwordEncoder;
	}
	
	public void createUser(UserDto inputUser) {
		User user = User.builder()
				.password(passwordEncoder.encode(inputUser.getPassword()))
				.age(inputUser.getAge())
				.name(inputUser.getName())
				.email(inputUser.getEmail())
				.gender(inputUser.getGender())
				.role("USER")
				.interests(Optional.ofNullable(inputUser
						.getInterestsId())
						.map(Set::stream)
						.orElseGet(Stream::empty)
						.map(id -> interestRepository.findById(id).orElse(null))
						.filter(Objects::nonNull)
						.collect(Collectors.toSet()))
				.prompt(Stream
						.ofNullable(inputUser.getPromptId())
						.map(id -> promptRepository.findById(id).orElse(null))
						.filter(Objects::nonNull)
						.findFirst().orElse(null))
				.promptValue(inputUser.getPromptValue())
				.build();
		User savedUser = userRepository.save(user);
		Person p = Person.builder().id(savedUser.getId()).build();
		personRepository.save(p);
	}
	
	public List<User> findAllUsers() {
		return userRepository.findAll();
	}
	
	public void updateResetPasswordToken(String token, String email) throws UserNotFoundException {
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
        	user.setResetPasswordToken(token);
        	user.setTokenTime(System.currentTimeMillis() + TOKEN_EXPIRATION);
        	userRepository.save(user);
        } else {
            throw new UserNotFoundException("Could not find any customer with the email " + email);
        }
    }
     
    public User getByResetPasswordToken(String token) {
        User user =  userRepository.findByResetPasswordToken(token);
        
        long currTime = System.currentTimeMillis();
        
        if (user.getTokenTime() < currTime) {
        	user.setTokenTime(null);
        	user.setResetPasswordToken(null);
        	return null;
        }
        
        return user;
    }
     
    public void updatePassword(User user, String newPassword) {
        String encodedPassword = passwordEncoder.encode(newPassword);
        user.setPassword(encodedPassword);
         
        user.setResetPasswordToken(null);
        user.setTokenTime(null);
        userRepository.save(user);
    }
	

}
