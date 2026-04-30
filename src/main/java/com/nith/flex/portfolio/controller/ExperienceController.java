package com.nith.flex.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nith.flex.portfolio.dto.ExperienceRequestDto;
import com.nith.flex.portfolio.service.ExperienceServiceV1;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/experiences")
@RequiredArgsConstructor
public class ExperienceController {
//	private final ExperienceServiceV1 experienceServiceV1;
//	
//	@PostMapping
//	@PreAuthorize("hasRole('ADMIN')")
//	public ResponseEntity<?> create(@RequestBody ExperienceRequestDto requestDto){
//		return ResponseEntity.ok(experienceServiceV1.create(requestDto));
//	}
//	
//	@GetMapping
//	public ResponseEntity<?> getAll(){
//		return ResponseEntity.ok(experienceServiceV1.getAll());
//	}
//	
//	@PreAuthorize("hasRole('ADMIN')")
//	@PutMapping("/{id}")
//	public ResponseEntity<?> update(@PathVariable Long id,@RequestBody ExperienceRequestDto requestDto){
//		return ResponseEntity.ok(experienceServiceV1.update(id, requestDto));
//	}
//	
//	@PreAuthorize("hasRole('ADMIN')")
//	@DeleteMapping
//	public ResponseEntity<?> delete(@PathVariable Long id){
//		return ResponseEntity.noContent().build();
//	}
//    
}
