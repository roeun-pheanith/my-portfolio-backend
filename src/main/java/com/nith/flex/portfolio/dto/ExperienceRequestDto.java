package com.nith.flex.portfolio.dto;

import java.time.LocalDate;
import java.util.Set;

import lombok.Data;

@Data
public class ExperienceRequestDto {
	
	private String title;
	private String company;
	private String companyUrl;
	private LocalDate startDate;
	private LocalDate endDate;
	private String location;
	private String description;
	private Boolean isCurrent;
	private String type;
	private Set<Long> skillIds;
	private Integer orderNumber;
	private String role;
}
