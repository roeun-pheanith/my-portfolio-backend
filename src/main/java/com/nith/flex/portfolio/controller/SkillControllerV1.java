package com.nith.flex.portfolio.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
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
@RequestMapping("/api/v1/skills")
public class SkillControllerV1 {
	
	private final SkillServiceV1 skillServiceV1;
	
	@GetMapping
	public ResponseEntity<?> getAll( ) {
		
		return ResponseEntity.ok(skillServiceV1.getAll());
	}
	
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> create(@RequestPart("data") SkillRequestDto skillRequestDto,@RequestPart("file") MultipartFile file){
		return ResponseEntity.status(HttpStatus.CREATED).body(skillServiceV1.create(skillRequestDto, file)); 
	}
	
	
	@PutMapping(value = "/{id}",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> update(@PathVariable("id") Long id , @RequestPart("data") SkillRequestDto skillRequestDto, @RequestPart(value ="file", required = false) MultipartFile file){
		return ResponseEntity.ok(skillServiceV1.update(id, skillRequestDto, file));
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable("id") Long id){
			skillServiceV1.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	
	

}
