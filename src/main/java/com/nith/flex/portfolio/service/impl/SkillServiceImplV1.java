package com.nith.flex.portfolio.service.impl;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.nith.flex.portfolio.dto.SkillRequestDto;
import com.nith.flex.portfolio.dto.SkillResponseDto;
import com.nith.flex.portfolio.entity.Skill;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.SkillMapper;
import com.nith.flex.portfolio.repository.SkillRepository;
import com.nith.flex.portfolio.service.FileStorageServiceV1;
import com.nith.flex.portfolio.service.SkillServiceV1;

@Service
@Transactional
public class SkillServiceImplV1 implements SkillServiceV1{
	
	@Autowired
	private SkillRepository skillRepository;
	
	@Autowired
	private SkillMapper skillMapper;
	
	@Autowired
	private FileStorageServiceV1 fileStorageService;
	
	@Transactional
	@Override
	public SkillResponseDto create(SkillRequestDto requestDto, MultipartFile file) {
		String storedName = fileStorageService.saveFile(file, "skill_icons");
		Skill skill = skillMapper.toSkill(requestDto);
		skill.setStoredImageName(storedName);
		skill.setIconImageName(file.getOriginalFilename());
		skill.setIconImageType(file.getContentType());
		skillRepository.save(skill);
		return skillMapper.toSkillResponseDto(skill);
	}
	
	@Override
	public Set<SkillResponseDto> getAll() {
		return skillRepository.findAll()
						.stream()
						.map(skill -> skillMapper.toSkillResponseDto(skill))
						.collect(Collectors.toSet());
		
	}

	@Override
	public SkillResponseDto update(Long id, SkillRequestDto skillToUpdate, MultipartFile file) {
		Skill skill = getById(id);
		skill.setCategory(skillToUpdate.getCategory());
		skill.setName(skillToUpdate.getName());
		
		if(file != null && !file.isEmpty()) {
			if(skill.getStoredImageName() != null) {
				fileStorageService.deleteFile(skill.getStoredImageName(), "skill_icons");
			}
			String newStoredName = fileStorageService.saveFile(file, "skill_icons");
			skill.setStoredImageName(newStoredName);
			skill.setIconImageName(file.getOriginalFilename());
			skill.setIconImageType(file.getContentType());
		}
		
		return skillMapper.toSkillResponseDto(skillRepository.save(skill));
	}

	@Override
	public void delete(Long id) {
		Skill skill = getById(id);
		if(skill.getStoredImageName() != null) {
			fileStorageService.deleteFile(skill.getStoredImageName(), "skill_icons");
		}
		skillRepository.delete(skill);
		
	}
	
	private Skill getById(Long id) {
		return skillRepository.findById(id)
						.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Skill with id= %d was not found".formatted(id), "404"));
	}

}
