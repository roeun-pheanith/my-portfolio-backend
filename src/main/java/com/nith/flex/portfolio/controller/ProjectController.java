package com.nith.flex.portfolio.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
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

import com.nith.flex.portfolio.dto.ProjectRequestDto;
import com.nith.flex.portfolio.service.ProjectServiceV1;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {
	
	private final ProjectServiceV1 projectService;
	
	@PostMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> create(@RequestPart ProjectRequestDto requestDto, @RequestParam List<MultipartFile> files){
		return ResponseEntity.ok(projectService.create(requestDto, files));
	}
	
	@GetMapping
	public ResponseEntity<?> getAll(){
		return ResponseEntity.ok(projectService.getAll());
	}
	
	@GetMapping("/featured")
	public ResponseEntity<?> getAllFeatured(){
		return ResponseEntity.ok(projectService.getAllFeatured());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getById(@PathVariable Long id){
		return ResponseEntity.ok(projectService.getById(id));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<?> update(@PathVariable Long id, @RequestPart ProjectRequestDto requestDto, @RequestParam("files") List<MultipartFile> files){
		return ResponseEntity.ok(projectService.update(id, requestDto, files));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
		projectService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
}
