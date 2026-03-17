package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.ExperienceRequestDto;
import com.nith.flex.portfolio.dto.ExperienceResponseDto;
import com.nith.flex.portfolio.entity.Experience;

@Mapper(componentModel = "spring", uses = {SkillMapper.class})
public abstract class ExperienceMapper {
	
	@Mapping(target = "id", ignore= true)
	@Mapping(target = "skills", source = "skillIds")
	public abstract Experience toExperience(ExperienceRequestDto experienceRequestDto);
	
	public abstract ExperienceResponseDto toExperienceResponseDto(Experience experience);
}
