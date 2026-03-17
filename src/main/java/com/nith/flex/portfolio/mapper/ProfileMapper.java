package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.ProfileRequestDto;
import com.nith.flex.portfolio.dto.ProfileResponseDto;
import com.nith.flex.portfolio.dto.SocialMediaRequestDto;
import com.nith.flex.portfolio.dto.SocialMediaResponseDto;
import com.nith.flex.portfolio.entity.Profile;
import com.nith.flex.portfolio.entity.SocialMedia;

@Mapper(componentModel = "spring")
public abstract class ProfileMapper extends BaseMapper {
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "user", ignore = true )
	@Mapping(target = "profileImageName", ignore = true)
	@Mapping(target = "profileImageType", ignore = true)
	@Mapping(target = "socialMedia", ignore = true)
	public abstract Profile toProfile(ProfileRequestDto profileRequestDto);
	
	@Mapping(target = "profileImageUrl", expression = "java(profile.getStoredProfileImageName() != null ? baseFileUrl + \"profiles/\" + profile.getStoredProfileImageName() : null)")
	@Mapping(target = "socialMedias", source = "socialMedia")
	public abstract ProfileResponseDto toProfileResponseDto(Profile profile);
	
	
	@Mapping(target = "id", ignore = true)
	@Mapping(target = "iconFileName", ignore = true)
	@Mapping(target = "iconFileType", ignore = true)
	public abstract SocialMedia toSocialMedia(SocialMediaRequestDto socialMediaRequestDto);
	
	@Mapping(target = "iconUrl", expression= "java(socialMedia.getStoredIconFileName() != null ? baseFileUrl + \"social_icons/\" + socialMedia.getStoredIconFileName() : null)")
	public abstract SocialMediaResponseDto toSocialMediaResponseDto(SocialMedia socialMedia);
	
	
}
