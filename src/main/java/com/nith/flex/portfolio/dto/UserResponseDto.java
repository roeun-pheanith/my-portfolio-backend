package com.nith.flex.portfolio.dto;

import java.util.Set;

import lombok.Data;

@Data
public class UserResponseDto {
	private String username;
	private String email;
	private Set<String> roles;
}
