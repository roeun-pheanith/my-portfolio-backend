package com.nith.flex.portfolio.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nith.flex.portfolio.dto.BlogPostRequestDto;
import com.nith.flex.portfolio.dto.BlogPostResponseDto;
import com.nith.flex.portfolio.entity.BlogPost;
import com.nith.flex.portfolio.entity.Tag;

@Mapper(componentModel = "spring")
public abstract class BlogPostMapper extends BaseMapper {

	@Mapping(target = "id", ignore = true)
	@Mapping(target = "slug", ignore = true)
	@Mapping(target = "publishedAt", ignore = true)
	@Mapping(target = "tags", ignore = true)
	@Mapping(target = "user", ignore = true)
	@Mapping(target = "viewCount", ignore = true)
	@Mapping(target = "thumbnailName", ignore = true)
	@Mapping(target = "thumbnailType", ignore = true)
	public abstract BlogPost toBlogPost(BlogPostRequestDto dto);

	@Mapping(target = "thumbnailUrl", expression = "java(blogPost.getStoredThumbnailName() != null ? baseFileUrl + \"blog_post/\" + blogPost.getStoredThumbnailName() : null)")
	public abstract BlogPostResponseDto toBlogPostResponseDto(BlogPost blogPost);

	
	protected String mapTagToString(Tag tag) {
		return tag !=null ? tag.getName() : null;
	}
}
