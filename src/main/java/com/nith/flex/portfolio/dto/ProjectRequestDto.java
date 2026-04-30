package com.nith.flex.portfolio.dto;

import java.util.List;
import java.util.Set;

import lombok.Data;

@Data
public class ProjectRequestDto {
	private String title;
	private String description;
	private String projectUrl;
	private String githubUrl;
	private Boolean isFeatured;
	private Set<Long> skillIds;
	
	private List<ProjectImageRequestDto> images;
	
}
