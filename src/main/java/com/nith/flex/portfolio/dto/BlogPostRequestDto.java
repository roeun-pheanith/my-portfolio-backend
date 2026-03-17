package com.nith.flex.portfolio.dto;

import java.util.Set;

import lombok.Data;

@Data
public class BlogPostRequestDto {
	
	private String title;
	private String content;
	private String excerpt;
	private String storedThumbnailName;
	private Boolean isPublished;
	private Set<String> tagNames;
}
