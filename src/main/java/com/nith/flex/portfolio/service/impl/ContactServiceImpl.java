package com.nith.flex.portfolio.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nith.flex.portfolio.dto.ContactRequestDto;
import com.nith.flex.portfolio.dto.ContactResponseDto;
import com.nith.flex.portfolio.entity.Contact;
import com.nith.flex.portfolio.exception.ApiException;
import com.nith.flex.portfolio.mapper.ContactMapper;
import com.nith.flex.portfolio.repository.ContactRepository;
import com.nith.flex.portfolio.service.ContactService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactServiceImpl implements ContactService {

	private final ContactRepository contactRepository;
	private final ContactMapper contactMapper;

	@Override
	public ContactResponseDto contactMessage(ContactRequestDto reqDto) {
		Contact contact = contactMapper.toContact(reqDto);
		contact.setIsRead(false);
		return contactMapper.toContactResponseDto(contactRepository.save(contact));
	}

	@Override
	public List<ContactResponseDto> getAllMessage() {
		return contactRepository.findAllByOrderByCreatedAtDesc().stream().map(contactMapper::toContactResponseDto)
				.collect(Collectors.toList());

	}

	@Override
	public ContactResponseDto getById(Long id) {
		return contactMapper.toContactResponseDto(getMessageById(id));
		
	}

	@Override
	public void markAsRead(Long id) {
		Contact contact = getMessageById(id);
		contact.setIsRead(true);
		contactRepository.save(contact);

	}

	@Override
	public void delete(Long id) {
		contactRepository.delete(getMessageById(id));

	}

	private Contact getMessageById(Long id) {
		return contactRepository.findById(id)
				.orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Message not found", "404"));
	}

}
