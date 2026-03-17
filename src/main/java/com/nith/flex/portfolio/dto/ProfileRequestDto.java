package com.nith.flex.portfolio.dto;

import lombok.Data;

@Data
public class ProfileRequestDto {
	
	private String fullName;
	private String headline;
	private String bio;
	private String location;
	private String storedProfileImageName;
}
