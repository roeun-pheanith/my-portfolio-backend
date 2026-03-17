package com.nith.flex.portfolio.dto;

import lombok.Data;

@Data
public class ProjectImageResponseDto {
	
	private Long id;
	private String fileName;
	private String imageUrl;
	private String caption;
	private Integer orderIndex;
	private Boolean isFeaturedImage;
}
