package com.nith.flex.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.SkillRequestDto;
import com.nith.flex.portfolio.service.SkillServiceV1;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/skills")
public class SkillControllerV1 {

	private final SkillServiceV1 skillServiceV1;

	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> create(@ModelAttribute SkillRequestDto requestDto, @RequestParam MultipartFile file) {
		return ResponseEntity.ok(skillServiceV1.create(requestDto, file));
	}

	
	@GetMapping
	public ResponseEntity<?> getAll() {
		return ResponseEntity.ok(skillServiceV1.getAll());
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id, @RequestPart SkillRequestDto requestDto,
			@RequestPart MultipartFile file) {
		return ResponseEntity.ok(skillServiceV1.update(id, requestDto, file));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		skillServiceV1.delete(id);
		return ResponseEntity.noContent().build();
	}

}
