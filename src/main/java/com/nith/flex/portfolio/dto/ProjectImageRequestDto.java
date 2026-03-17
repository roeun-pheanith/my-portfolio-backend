package com.nith.flex.portfolio.dto;

import lombok.Data;

@Data
public class ProjectImageRequestDto {
	private String fileName;
	private String storedFileName;
	private String caption;
	private Integer orderIndex;
	private Boolean isFeaturedImage;
}
