package com.nith.flex.portfolio.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.Data;

@Data
public class ExperienceResponseDto {
	private Long id;
	private String title;
	private String company;
	private String companyUrl;
	private String location;
	private LocalDate startDate;
	private LocalDate endDate;
	private String description;
	private Boolean isCurrent;
	private String type;
	private Set<SkillResponseDto> skills;
}
