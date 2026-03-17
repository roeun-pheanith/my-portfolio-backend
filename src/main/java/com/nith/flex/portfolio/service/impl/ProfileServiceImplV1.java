package com.nith.flex.portfolio.service.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.ProfileRequestDto;
import com.nith.flex.portfolio.dto.ProfileResponseDto;
import com.nith.flex.portfolio.dto.SocialMediaRequestDto;
import com.nith.flex.portfolio.dto.SocialMediaResponseDto;
import com.nith.flex.portfolio.entity.Profile;
import com.nith.flex.portfolio.entity.SocialMedia;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.ProfileMapper;
import com.nith.flex.portfolio.repository.ProfileRepository;
import com.nith.flex.portfolio.repository.SocialMediaRepository;
import com.nith.flex.portfolio.service.FileStorageServiceV1;
import com.nith.flex.portfolio.service.ProfileService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfileServiceImplV1 implements ProfileService {

	private final ProfileRepository profileRepository;
	private final FileStorageServiceV1 fileStorageServiceV1;
	private final ProfileMapper profileMapper;
	private final SocialMediaRepository socialMediaRepository;

	@Override
	public ProfileResponseDto getProfile() {
		return profileMapper.toProfileResponseDto(getProfileById(1L));
	}

	@Override
	public ProfileResponseDto updateProfile(ProfileRequestDto req, MultipartFile photoFile) {
		Profile profile = getProfileById(1L);
		profile.setBio(req.getBio());
		profile.setFullName(req.getFullName());
		profile.setHeadline(req.getHeadline());
		profile.setLocation(req.getLocation());

		

		if (photoFile != null && !photoFile.isEmpty()) {
			
			if (profile.getStoredProfileImageName() != null) {
				fileStorageServiceV1.deleteFile(profile.getStoredProfileImageName(), "profiles");
			}
			String storedName = fileStorageServiceV1.saveFile(photoFile, "profiles");
			profile.setProfileImageName(photoFile.getOriginalFilename());
			profile.setProfileImageType(photoFile.getContentType());
			profile.setStoredProfileImageName(storedName);
		}

		return profileMapper.toProfileResponseDto(profileRepository.save(profile));
	}

	@Override
	public Set<SocialMediaResponseDto> getSocialLinks() {
		return socialMediaRepository.findAll().stream().map(soc -> profileMapper.toSocialMediaResponseDto(soc))
				.collect(Collectors.toSet());
	}

	@Transactional
	@Override
	public Set<SocialMediaResponseDto> updateSocialLinks(Set<SocialMediaRequestDto> reqs, Set<MultipartFile> files) {

		Profile profile = getProfileById(1L);
		profile.getSocialMedia().forEach(sm ->{
			if(sm.getStoredIconFileName() != null) {
				fileStorageServiceV1.deleteFile(sm.getStoredIconFileName(), "social_icons");
			}
		});
		profile.getSocialMedia().clear();
		Map<String, MultipartFile> fileMap = new HashMap<>();
		if (files != null) {
			files.forEach(file -> {
				String plateformKey = file.getOriginalFilename().split("\\.")[0].toLowerCase();
				fileMap.put(plateformKey, file);
			});
		}

		reqs.forEach(req -> {
			SocialMedia sm = new SocialMedia();
			sm.setPlatformName(req.getPlatformName());
			sm.setUrl(req.getUrl());

			MultipartFile matchingFile = fileMap.get(req.getPlatformName().toLowerCase());
			if (matchingFile != null && !matchingFile.isEmpty()) {
				String storedName = fileStorageServiceV1.saveFile(matchingFile, "social_icons");
				sm.setStoredIconFileName(storedName);
				sm.setIconFileType(matchingFile.getContentType());
			}
			profile.getSocialMedia().add(sm);

		});
		Profile savedProfile = profileRepository.save(profile);
		return savedProfile.getSocialMedia().stream().map(sm -> profileMapper.toSocialMediaResponseDto(sm))
				.collect(Collectors.toSet());
	}

	private Profile getProfileById(Long id) {
		return profileRepository.findById(1L)
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "There is no Profile", "404"));
	}

}
