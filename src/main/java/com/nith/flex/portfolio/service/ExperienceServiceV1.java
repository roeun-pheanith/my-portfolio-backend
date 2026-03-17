package com.nith.flex.portfolio.service;

import java.util.Set;

import com.nith.flex.portfolio.dto.ExperienceRequestDto;
import com.nith.flex.portfolio.dto.ExperienceResponseDto;

public interface ExperienceServiceV1 {
	
	ExperienceResponseDto create(ExperienceRequestDto requestDto);
	Set<ExperienceResponseDto> getAll();
	ExperienceResponseDto update(Long id, ExperienceRequestDto requestDto);
	void delete(Long id);
}
