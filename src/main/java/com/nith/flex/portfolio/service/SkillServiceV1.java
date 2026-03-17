package com.nith.flex.portfolio.service;

import java.util.Set;

import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.SkillRequestDto;
import com.nith.flex.portfolio.dto.SkillResponseDto;

public interface SkillServiceV1 {
	SkillResponseDto create(SkillRequestDto requestDto, MultipartFile file);

	Set<SkillResponseDto> getAll();
	
	SkillResponseDto update(Long id, SkillRequestDto skillToUpdate,MultipartFile file);
	void delete(Long id);

}
