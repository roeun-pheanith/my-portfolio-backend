package com.nith.flex.portfolio.dto;

import java.time.LocalDateTime;
import java.util.Set;

import lombok.Data;

@Data
public class BlogPostResponseDto {
	
	private Long id;
	private String title;
	private String content;
	private String excerpt;
	private String thumbnailUrl;
	private Long viewCount;
	private LocalDateTime publishedAt;
	private Set<String> tags;
}
