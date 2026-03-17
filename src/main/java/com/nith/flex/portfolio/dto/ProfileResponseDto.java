package com.nith.flex.portfolio.dto;

import java.util.Set;

import lombok.Data;

@Data
public class ProfileResponseDto {
	private Long id;
	private String fullName;
	private String headline;
	private String bio;
	private String location;
	private String profileImageUrl;
	private Set<SocialMediaResponseDto> socialMedias;
}
