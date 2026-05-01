package com.nith.flex.portfolio.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nith.flex.portfolio.dto.ContactRequestDto;
import com.nith.flex.portfolio.service.ContactService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contacts")
@RequiredArgsConstructor
public class ContactController {
	private final ContactService contactService;
	
	@PostMapping
	public ResponseEntity<?> sendMessage(@RequestBody ContactRequestDto requestDto){
		return ResponseEntity.ok(contactService.contactMessage(requestDto));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public ResponseEntity<?> getAll(){
		return ResponseEntity.ok(contactService.getAllMessage());
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("{id}")
	public ResponseEntity<?> getById(@PathVariable Long id){
		return ResponseEntity.ok(contactService.getById(id));
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/{id}")
	public ResponseEntity<?> markAsRead(@PathVariable Long id){
		contactService.markAsRead(id);
		return ResponseEntity.noContent().build();
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id){
		contactService.delete(id);
		return ResponseEntity.noContent().build();
	}
	
	
}
