package com.nith.flex.portfolio.service;

import java.util.Set;

import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.ProfileRequestDto;
import com.nith.flex.portfolio.dto.ProfileResponseDto;
import com.nith.flex.portfolio.dto.SocialMediaRequestDto;
import com.nith.flex.portfolio.dto.SocialMediaResponseDto;

public interface ProfileService {
	ProfileResponseDto getProfile();
	ProfileResponseDto updateProfile(ProfileRequestDto requestDto, MultipartFile photoFile);
	
	Set<SocialMediaResponseDto> getSocialLinks();
	Set<SocialMediaResponseDto> updateSocialLinks(Set<SocialMediaRequestDto> requestDtos, Set<MultipartFile> files);
}
