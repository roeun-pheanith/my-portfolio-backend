package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.ProjectImageRequestDto;
import com.nith.flex.portfolio.dto.ProjectImageResponseDto;
import com.nith.flex.portfolio.dto.ProjectRequestDto;
import com.nith.flex.portfolio.dto.ProjectResponseDto;
import com.nith.flex.portfolio.entity.Project;
import com.nith.flex.portfolio.entity.ProjectImage;

@Mapper(componentModel = "spring", uses = {SkillMapper.class} )

public abstract class ProjectMapper extends BaseMapper{

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "skills", source = "skillIds")
	@Mapping(target = "images", ignore = true)
	public abstract Project toProject(ProjectRequestDto dto);
	
	
	
	@Mapping(target = "imagesResponse",source = "images" )
	public abstract ProjectResponseDto toProjectResponseDto(Project project);
	
	
	@Mapping(target = "id", ignore = true)
//	@Mapping(target= "fileType", ignore = true)
//	@Mapping(target= "fileName", ignore = true)
	public abstract ProjectImage toProjectImage(ProjectImageRequestDto dto);
	
	@Mapping(target = "imageUrl", expression = "java(img.getStoredFileName() != null ? baseFileUrl + \"projects/\" + img.getStoredFileName() : null)")
	public abstract ProjectImageResponseDto toProjectImageResponseDto(ProjectImage img);
	
	
	
}
