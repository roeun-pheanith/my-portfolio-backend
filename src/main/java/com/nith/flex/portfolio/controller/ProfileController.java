package com.nith.flex.portfolio.controller;

import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.ProfileRequestDto;
import com.nith.flex.portfolio.dto.SocialMediaRequestDto;
import com.nith.flex.portfolio.service.ProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/profiles")
@RequiredArgsConstructor
public class ProfileController {

	private final ProfileService profileService;

	@GetMapping
	public ResponseEntity<?> getProfile() {
		return ResponseEntity.ok(profileService.getProfile());
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> updateProfile(@ModelAttribute ProfileRequestDto req,
			@RequestPart(required = false) MultipartFile file) {
		return ResponseEntity.ok(profileService.updateProfile(req, file));
	}

	@GetMapping("/links")
	public ResponseEntity<?> getSocialLinks() {
		return ResponseEntity.ok(profileService.getSocialLinks());
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/links")
	public ResponseEntity<?> updateLink(@RequestPart List<SocialMediaRequestDto> requests,
			@RequestPart(value = "files", required = false) List<MultipartFile> files) {
		return ResponseEntity.ok(profileService.updateSocialLinks(requests, files));
	}

}
