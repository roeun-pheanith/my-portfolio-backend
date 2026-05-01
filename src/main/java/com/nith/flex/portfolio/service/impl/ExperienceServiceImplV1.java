package com.nith.flex.portfolio.service.impl;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.nith.flex.portfolio.dto.ExperienceRequestDto;
import com.nith.flex.portfolio.dto.ExperienceResponseDto;
import com.nith.flex.portfolio.entity.Experience;
import com.nith.flex.portfolio.entity.Skill;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.helper.ExperienceType;
import com.nith.flex.portfolio.mapper.ExperienceMapper;
import com.nith.flex.portfolio.mapper.SkillMapper;
import com.nith.flex.portfolio.repository.ExperienceRepository;
import com.nith.flex.portfolio.repository.SkillRepository;
import com.nith.flex.portfolio.service.ExperienceServiceV1;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ExperienceServiceImplV1 implements ExperienceServiceV1 {

	private final ExperienceRepository experienceRepository;

	private final ExperienceMapper experienceMapper;
	private final SkillMapper skillMapper;
	private final SkillRepository skillRepository;

	@Override
	public ExperienceResponseDto create(ExperienceRequestDto requestDto) {
		Experience experience = experienceMapper.toExperience(requestDto);
		if(requestDto.getSkillIds()!=null && !requestDto.getSkillIds().isEmpty()) {
			List<Skill> skills = skillRepository.findAllById(requestDto.getSkillIds());
			experience.getSkills().addAll(skills);
		}
		experience = experienceRepository.save(experience);
		return experienceMapper.toExperienceResponseDto(experience);
	}

	@Override
	public Set<ExperienceResponseDto> getAll() {
		return experienceRepository.findAllByOrderByStartDateDesc().stream()
				.map(exp -> experienceMapper.toExperienceResponseDto(exp)).collect(Collectors.toCollection(LinkedHashSet::new));
	}

	@Override
	public ExperienceResponseDto update(Long id, ExperienceRequestDto requestDto) {
		Experience exp = findById(id);
		exp.setCompany(requestDto.getCompany());
		exp.setCompanyUrl(requestDto.getCompanyUrl());
		exp.setDescription(requestDto.getDescription());
		exp.setEndDate(requestDto.getEndDate());
		exp.setStartDate(requestDto.getStartDate());
		exp.setIsCurrent(requestDto.getIsCurrent());
		exp.setLocation(requestDto.getLocation());
		exp.setTitle(requestDto.getTitle());
		exp.setOrderNumber(requestDto.getOrderNumber());
		exp.setRole(requestDto.getRole());
		if (Objects.nonNull(requestDto.getType())) {
			exp.setType(ExperienceType.valueOf(requestDto.getType().toUpperCase()));
		}

		if (requestDto.getSkillIds() != null) {
			Set<Skill> skills = requestDto.getSkillIds().stream().map(skillId -> skillMapper.mapIdToSkill(skillId))
					.collect(Collectors.toSet());
			exp.setSkills(skills);
		}

		return experienceMapper.toExperienceResponseDto(experienceRepository.save(exp));
	}

	@Override
	public void delete(Long id) {
		Experience experience = findById(id);
		experienceRepository.delete(experience);

	}

	private Experience findById(Long id) {
		return experienceRepository.findById(id).orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND,
				"Experience with id= %d was not found.".formatted(id), "404"));
	}

}
