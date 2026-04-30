package com.nith.flex.portfolio.dto;

import lombok.Data;

@Data
public class ProjectImageRequestDto {

	private String caption;
	private Integer orderIndex;
	private Boolean isFeaturedImage;
}
