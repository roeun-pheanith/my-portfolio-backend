package com.nith.flex.portfolio.service.impl;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.ProjectImageRequestDto;
import com.nith.flex.portfolio.dto.ProjectRequestDto;
import com.nith.flex.portfolio.dto.ProjectResponseDto;
import com.nith.flex.portfolio.entity.Project;
import com.nith.flex.portfolio.entity.ProjectImage;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.ProjectMapper;
import com.nith.flex.portfolio.mapper.SkillMapper;
import com.nith.flex.portfolio.repository.ProjectImageRepository;
import com.nith.flex.portfolio.repository.ProjectRepository;
import com.nith.flex.portfolio.service.FileStorageServiceV1;
import com.nith.flex.portfolio.service.ProjectServiceV1;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProjectServiceImplV1 implements ProjectServiceV1 {

	private final ProjectRepository projectRepository;

	private final ProjectMapper projectMapper;

	private final FileStorageServiceV1 fileStorageService;

	private final SkillMapper skillMapper;

	@Override
	public ProjectResponseDto create(ProjectRequestDto requestDto, Set<MultipartFile> imageFiles) {
		Project project = projectMapper.toProject(requestDto);
		if (requestDto.getSkillIds() != null) {
			project.setSkills(requestDto.getSkillIds().stream().map(id -> skillMapper.mapIdToSkill(id))
					.collect(Collectors.toSet()));
		}

		if (imageFiles != null && !imageFiles.isEmpty()) {
			imageFiles.forEach(file -> {
				String storedName = fileStorageService.saveFile(file, "projects");
				ProjectImage projectImage = new ProjectImage();

				projectImage.setStoredFileName(storedName);
				projectImage.setFileName(file.getOriginalFilename());
				projectImage.setFileType(file.getContentType());

				project.getImages().add(projectImage);
			});
		}
		Project savedProject = projectRepository.save(project);

		return projectMapper.toProjectResponseDto(savedProject);
	}

	@Override
	public Set<ProjectResponseDto> getAllFeatured() {
		return projectRepository.findByIsFeaturedTrue().stream()
				.map(project -> projectMapper.toProjectResponseDto(project)).collect(Collectors.toSet());
	}

	@Override
	public ProjectResponseDto getById(Long id) {
		Project project = findById(id);
		return projectMapper.toProjectResponseDto(project);
	}

	@Override
	public ProjectResponseDto update(Long id, ProjectRequestDto requestDto, Set<MultipartFile> newImageFiles) {
		Project project = findById(id);
		project.setTitle(requestDto.getTitle());
		project.setDescription(requestDto.getDescription());
		project.setGithubUrl(requestDto.getGithubUrl());
		project.setIsFeatured(requestDto.getIsFeatured());
		project.setProjectUrl(requestDto.getProjectUrl());
		
		project.setSkills(requestDto.getSkillIds().stream().map(skillId -> skillMapper.mapIdToSkill(skillId))
				.collect(Collectors.toSet()));
		if (newImageFiles != null && !newImageFiles.isEmpty()) {
			project.getImages().forEach(image -> fileStorageService.deleteFile(image.getStoredFileName(), "projects"));
			project.getImages().clear();
			newImageFiles.forEach(file -> {
				ProjectImage pi = new ProjectImage();
				String storedName = fileStorageService.saveFile(file, "projects");
				pi.setStoredFileName(storedName);
				pi.setFileName(file.getOriginalFilename());
				pi.setFileType(file.getContentType());
				
				project.getImages().add(pi);
			});
		}

		return projectMapper.toProjectResponseDto(projectRepository.save(project));
	}

	private Project findById(Long id) {
		return projectRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,
				"Project with id= %d was not found.".formatted(id), "404"));
	}

	@Override
	public void delete(Long id) {
		Project project = findById(id);
		project.getImages().forEach(projectImage -> {
			fileStorageService.deleteFile(projectImage.getStoredFileName(), "projects");

		});
		projectRepository.delete(project);
	}

	@Override
	public Set<ProjectResponseDto> getAll() {

		return projectRepository.findAll().stream().map(project -> projectMapper.toProjectResponseDto(project))
				.collect(Collectors.toSet());
	}

}
