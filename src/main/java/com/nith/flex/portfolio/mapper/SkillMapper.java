package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.SkillRequestDto;
import com.nith.flex.portfolio.dto.SkillResponseDto;
import com.nith.flex.portfolio.entity.Skill;

@Mapper(componentModel = "spring")
public abstract class SkillMapper extends BaseMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "iconImageName", ignore = true)
	@Mapping(target = "iconImageType", ignore = true)
	public abstract Skill toSkill(SkillRequestDto skillRequestDto);

	@Mapping(target = "iconUrl", expression = "java(skill.getStoredImageName() != null ? baseFileUrl + \"skill_icons/\" + skill.getStoredImageName() : null)")
	public abstract SkillResponseDto toSkillResponseDto(Skill skill);

	public Skill mapIdToSkill(Long id) {
		if (id == null)
			return null;
		Skill skill = new Skill();
		skill.setId(id);
		return skill;

	}
}
