package com.nith.flex.portfolio.service.impl;

import java.util.HashSet;
import java.util.List;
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
import com.nith.flex.portfolio.entity.Skill;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.ProjectMapper;
import com.nith.flex.portfolio.repository.ProjectRepository;
import com.nith.flex.portfolio.repository.SkillRepository;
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

	private final SkillRepository skillRepository;

	@Transactional
	@Override
	public ProjectResponseDto create(ProjectRequestDto requestDto, List<MultipartFile> imageFiles) {
		Project project = projectMapper.toProject(requestDto);
		if (requestDto.getSkillIds() != null && !requestDto.getSkillIds().isEmpty()) {
			Set<Skill> skills = new HashSet<Skill>(skillRepository.findAllById(requestDto.getSkillIds()));
			project.setSkills(skills);
		}

		if (imageFiles != null && !imageFiles.isEmpty()) {
			for (int i = 0; i < imageFiles.size(); i++) {
				String storedName = fileStorageService.saveFile(imageFiles.get(i), "projects");
				ProjectImage projectImage = new ProjectImage();

				projectImage.setStoredFileName(storedName);
				projectImage.setFileName(imageFiles.get(i).getOriginalFilename());
				projectImage.setFileType(imageFiles.get(i).getContentType());

				if (requestDto.getImages() != null && i < requestDto.getImages().size()) {
					ProjectImageRequestDto reqImage = requestDto.getImages().get(i);
					projectImage.setCaption(reqImage.getCaption());
					projectImage.setOrderIndex(reqImage.getOrderIndex());
					projectImage.setIsFeaturedImage(reqImage.getIsFeaturedImage());
				}
				project.getImages().add(projectImage);
			}
		}
		return projectMapper.toProjectResponseDto(projectRepository.save(project));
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
	public ProjectResponseDto update(Long id, ProjectRequestDto requestDto, List<MultipartFile> newImageFiles) {
		Project project = findById(id);
		project.setTitle(requestDto.getTitle());
		project.setDescription(requestDto.getDescription());
		project.setGithubUrl(requestDto.getGithubUrl());
		project.setIsFeatured(requestDto.getIsFeatured());
		project.setProjectUrl(requestDto.getProjectUrl());

		if(requestDto.getSkillIds() != null && !requestDto.getSkillIds().isEmpty()) {
			
		}
		if (newImageFiles != null && !newImageFiles.isEmpty()) {
			project.getImages().forEach(image -> fileStorageService.deleteFile(image.getStoredFileName(), "projects"));
			project.getImages().clear();
			for(int i=0; i< newImageFiles.size(); i++) {
				String storedFileName = fileStorageService.saveFile(newImageFiles.get(i), "projects");
				ProjectImage image = new ProjectImage();
				
				image.setStoredFileName(storedFileName);
				image.setFileName(newImageFiles.get(i).getOriginalFilename());
				image.setFileType(newImageFiles.get(i).getContentType());
				if(requestDto.getImages()!= null && !requestDto.getImages().isEmpty()) {
					image.setCaption(requestDto.getImages().get(i).getCaption());
					image.setOrderIndex(requestDto.getImages().get(i).getOrderIndex());
					image.setIsFeaturedImage(requestDto.getImages().get(i).getIsFeaturedImage());
				}
				
				project.getImages().add(image);
			}
			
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
