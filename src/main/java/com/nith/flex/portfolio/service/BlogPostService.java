package com.nith.flex.portfolio.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.BlogPostRequestDto;
import com.nith.flex.portfolio.dto.BlogPostResponseDto;

public interface BlogPostService {
	
	BlogPostResponseDto create(BlogPostRequestDto reqDto, MultipartFile thumbnail);
	List<BlogPostResponseDto> getAll();
	List<BlogPostResponseDto> getAllPublished();
	BlogPostResponseDto getBySlug(String slug);
	List<BlogPostResponseDto> getByTag(String tagName);
	BlogPostResponseDto update(Long id,BlogPostRequestDto reqDto,MultipartFile thumbnail );
	void delete(Long id);
	void togglePublishStatus(Long id);
	void incrementViewCount(String slug);
}
