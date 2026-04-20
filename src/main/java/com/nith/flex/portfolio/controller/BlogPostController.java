package com.nith.flex.portfolio.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.BlogPostRequestDto;
import com.nith.flex.portfolio.service.BlogPostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class BlogPostController {

	private final BlogPostService blogPostService;

	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<?> createPost(@ModelAttribute BlogPostRequestDto blogPostRequestDto,
			@RequestParam(required = false) MultipartFile file) {
		return ResponseEntity.ok(blogPostService.create(blogPostRequestDto, file));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/admin/all")
	public ResponseEntity<?> getAll() {
		return ResponseEntity.ok(blogPostService.getAll());
	}

	@GetMapping
	public ResponseEntity<?> getAllPublic() {
		return ResponseEntity.ok(blogPostService.getAllPublished());
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> update(@PathVariable Long id, @ModelAttribute BlogPostRequestDto blogPostRequestDto,
			@RequestParam(required = false) MultipartFile file) {
		return ResponseEntity.ok(blogPostService.update(id, blogPostRequestDto, file));
	}

	@GetMapping("/slug/{slug}")
	public ResponseEntity<?> getBySlug(@PathVariable String slug) {
		return ResponseEntity.ok(blogPostService.getBySlug(slug));
	}

	@GetMapping("/tag/{tag}")
	public ResponseEntity<?> getByTag(@PathVariable String tag) {
		return ResponseEntity.ok(blogPostService.getByTag(tag));
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> delete(@PathVariable Long id) {
		blogPostService.delete(id);
		return ResponseEntity.ok().build();
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PatchMapping("/{id}/toggle")
	public ResponseEntity<?> togglePublishStatus(@PathVariable Long id) {
		blogPostService.togglePublishStatus(id);
		return ResponseEntity.ok().build();
	}

	@GetMapping("/{slug}/view")
	public ResponseEntity<?> incrementViewCount(@PathVariable String slug) {
		blogPostService.incrementViewCount(slug);
		return ResponseEntity.ok().build();
	}

}
