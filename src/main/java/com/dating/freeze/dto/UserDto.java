package com.dating.freeze.dto;

import java.util.Set;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
	
	private Long id;
	private Set<Long> interestsId;
	private String name;
	private String password;
	private String email;
	private Integer age;
	private Set<Long> commentsReceivedId;
	private Set<Long> commentsWrittenId;
	private Long promptId;
	private String promptValue;
	private String gender;
	private String role;
}
