package com.nith.flex.portfolio.service;

import java.util.List;

import com.nith.flex.portfolio.dto.ContactRequestDto;
import com.nith.flex.portfolio.dto.ContactResponseDto;

public interface ContactService {
	ContactResponseDto contactMessage(ContactRequestDto reqDto);
	List<ContactResponseDto> getAllMessage();
	ContactResponseDto getById(Long id);
	void markAsRead(Long id);
	void delete(Long id);
}
