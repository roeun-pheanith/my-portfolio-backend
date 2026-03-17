package com.nith.flex.portfolio.dto;

import java.util.List;
import java.util.Set;

import com.nith.flex.portfolio.entity.ProjectImage;
import com.nith.flex.portfolio.entity.Skill;

import lombok.Data;

@Data
public class ProjectResponseDto {
	
	private Long id;
	private String title;
	private String description;
	private String projectUrl;
	private String githubUrl;
	private Boolean isFeatured;
	private Set<SkillResponseDto> skills;
	private List<ProjectImageResponseDto> imagesResponse;
}
