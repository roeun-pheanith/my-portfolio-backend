package com.nith.flex.portfolio.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nith.flex.portfolio.dto.TagRequestDto;
import com.nith.flex.portfolio.dto.TagResponseDto;
import com.nith.flex.portfolio.entity.Tag;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.repository.TagRepository;
import com.nith.flex.portfolio.service.TagService;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

	private final TagRepository tagRepository;

	@Override
	public TagResponseDto create(TagRequestDto reqDto) {
		Tag tag = new Tag();
		tag.setName(reqDto.getName());
		tagRepository.save(tag);
		return new TagResponseDto(tag.getId(), tag.getName());
		
	}

	@Override
	public List<TagResponseDto> getAllTags() {

		return tagRepository.findAll().stream().map(tag -> {
			return new TagResponseDto(tag.getId(), tag.getName());
		}).collect(Collectors.toList());
	}

	@Override
	public TagResponseDto update(Long id, TagRequestDto requestDto) {
		Tag tag = getById(id);
		tag.setName(requestDto.getName());
		tagRepository.save(tag);
		return new TagResponseDto(tag.getId(), tag.getName());
	}

	@Override
	public void delete(Long id) {
		tagRepository.delete(getById(id));

	}

	private Tag getById(Long id) {
		return tagRepository.findById(id)
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Tag not found!", "404"));
	}

}
