package com.nith.flex.portfolio.service;

import java.util.List;

import com.nith.flex.portfolio.dto.TagRequestDto;
import com.nith.flex.portfolio.dto.TagResponseDto;

public interface TagService {
	TagResponseDto create(TagRequestDto reqDto);
	List<TagResponseDto> getAllTags();
	TagResponseDto update(Long id, TagRequestDto requestDto);
	void delete(Long id);
}
