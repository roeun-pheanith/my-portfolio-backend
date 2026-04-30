package com.nith.flex.portfolio.service;

import java.util.List;
import java.util.Set;

import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.ProjectRequestDto;
import com.nith.flex.portfolio.dto.ProjectResponseDto;

public interface ProjectServiceV1 {
	ProjectResponseDto create(ProjectRequestDto requestDto, List<MultipartFile> imageFiles);
	Set<ProjectResponseDto> getAll();
	Set<ProjectResponseDto> getAllFeatured();
	ProjectResponseDto getById(Long id);
	ProjectResponseDto update(Long id, ProjectRequestDto requestDto, List<MultipartFile> newImageFiles);
	void delete(Long id);
}
